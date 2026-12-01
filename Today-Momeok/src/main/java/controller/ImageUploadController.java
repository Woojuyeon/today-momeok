package controller;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Locale;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.stream.MemoryCacheImageInputStream;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;

public final class ImageUploadController {

    private static final int MAX_IMAGE_BYTES = 5 * 1024 * 1024;
    private static final long MAX_IMAGE_PIXELS = 16_000_000;

    private ImageUploadController() {
    }

    public record UploadedImage(byte[] bytes, String extension) {
    }

    /**
     * 첨부 이미지와 검증된 확장자를 반환한다. 파일이 선택되지 않으면 null을 반환한다.
     */
    public static UploadedImage read(HttpServletRequest request, String fieldName)
            throws ServletException, IOException {
        return read(getPart(request, fieldName));
    }

    public static Part getPart(HttpServletRequest request, String fieldName)
            throws ServletException, IOException {
        String contentType = request.getContentType();
        if (contentType == null || !contentType.split(";", 2)[0].trim().equalsIgnoreCase("multipart/form-data")) {
            return null;
        }

        return request.getPart(fieldName);
    }

    public static UploadedImage read(Part part) throws IOException {
        if (part == null) {
            return null;
        }

        String filename = part.getSubmittedFileName();
        long size = part.getSize();
        if (size == 0 && (filename == null || filename.isEmpty())) {
            return null;
        }
        if (size > MAX_IMAGE_BYTES) {
            throw new IOException("이미지는 5 MB 이하로 선택해주세요.");
        }

        byte[] bytes;
        try (InputStream input = part.getInputStream()) {
            bytes = input.readNBytes(MAX_IMAGE_BYTES + 1);
        }
        if (bytes.length > MAX_IMAGE_BYTES) {
            throw new IOException("이미지는 5 MB 이하로 선택해주세요.");
        }
        return new UploadedImage(bytes, detectExtension(bytes, filename));
    }

    private static String detectExtension(byte[] bytes, String filename) throws IOException {
        try (ImageInputStream input = new MemoryCacheImageInputStream(new ByteArrayInputStream(bytes))) {
            Iterator<ImageReader> readers = ImageIO.getImageReaders(input);
            if (!readers.hasNext()) {
                throw new IOException("JPEG, PNG, GIF 또는 BMP 이미지를 선택해주세요.");
            }

            ImageReader reader = readers.next();
            try {
                String format = reader.getFormatName().toLowerCase(Locale.ROOT);
                String extension = switch (format) {
                    case "jpeg" -> filename != null && filename.toLowerCase(Locale.ROOT).endsWith(".jpeg")
                            ? "jpeg" : "jpg";
                    case "png", "gif", "bmp" -> format;
                    default -> throw new IOException("JPEG, PNG, GIF 또는 BMP 이미지를 선택해주세요.");
                };
                reader.setInput(input, true, true);
                if ((long) reader.getWidth(0) * reader.getHeight(0) > MAX_IMAGE_PIXELS) {
                    throw new IOException("이미지는 1,600만 픽셀 이하로 선택해주세요.");
                }
                reader.read(0);
                return extension;
            } finally {
                reader.dispose();
            }
        }
    }
}
