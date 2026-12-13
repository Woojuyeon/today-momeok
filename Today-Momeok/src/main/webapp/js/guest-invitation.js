const copyButton = document.querySelector("[data-copy-invitation]");
const inviteInput = document.getElementById("inviteUrl");
const copyStatus = document.getElementById("invite-copy-status");

if (copyButton && inviteInput && copyStatus) {
    copyButton.addEventListener("click", async () => {
        copyButton.disabled = true;
        let copied = false;
        try {
            if (navigator.clipboard && window.isSecureContext) {
                await navigator.clipboard.writeText(inviteInput.value);
                copied = true;
            }
        } catch {
            copied = false;
        }
        if (!copied) {
            inviteInput.focus();
            inviteInput.select();
            inviteInput.setSelectionRange(0, inviteInput.value.length);
            try {
                copied = document.execCommand("copy");
            } catch {
                copied = false;
            }
        }
        copyStatus.textContent = copied
            ? "초대 링크를 복사했어요. 함께 먹을 친구에게 보내 주세요."
            : "초대 링크를 선택했어요. 복사하거나 길게 눌러 친구에게 보내 주세요.";
        copyButton.disabled = false;
    });
}
