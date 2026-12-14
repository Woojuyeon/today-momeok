package controller;

import java.util.HashMap;


import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import controller.favoriteGroup.AddFavoriteGroupMemberController;
import controller.favoriteGroup.RemoveFavoriteGroupMemberController;
import controller.favoriteGroup.CreateFavoriteGroupController;
import controller.favoriteGroup.EditFavoriteGroupController;
import controller.favoriteGroup.DeleteFavoriteGroupController;
import controller.favoriteGroup.FavoriteGroupListController;
import controller.page.FavoriteGroupPageController;
import controller.page.MakeGroupPageController;
import controller.foodlog.FoodlogController;
import controller.group.AddMemberController;
import controller.group.ApplyMemberGroupController;
import controller.group.ConfirmGroupController;
import controller.group.GuestLinkGroupController;
import controller.group.GuestMemberGroupController;
import controller.group.GuestPreferenceListGroupController;
import controller.group.GuestPreferenceSearchGroupController;
import controller.group.GuestPreferenceAddGroupController;
import controller.group.GuestPreferenceDeleteGroupController;
import controller.group.DeleteMemberGroupController;
import controller.page.UsermenuPageController;
import controller.page.MainViewController;
import controller.preference.PreferenceController;
import controller.preference.QuickPreferenceController;
import controller.preference.PreferenceController.Action;
import controller.recommendation.ResultRecommendationController;
import controller.user.*;
import controller.page.FoodPageController;
import controller.food.CreateFoodController;
import controller.food.FoodSearchController;
import controller.food.FoodDetailController;
import controller.page.FoodUpdatePageController;
import controller.food.UpdateFoodController;
import controller.food.FoodDeleteController;

public class RequestMapping {
    private static final Logger logger = LoggerFactory.getLogger(DispatcherServlet.class);
    
    // 각 요청 uri에 대한 controller 객체를 저장할 HashMap 생성
    private Map<String, Controller> mappings = new HashMap<String, Controller>();

    public void initMapping() {
    	// 각 uri에 대응되는 controller 객체를 생성 및 저장
        // mappings.put("/", new ForwardController("index.jsp"));        
        // mappings.put("/user/login/form", new ForwardController("/user/loginForm.jsp"));  // 아래의 요청으로 통합
        mappings.put("/login", new LoginController()); //맨 처음 로그인 페이지 화면
        mappings.put("/user/login", new LoginController()); //로그인 후 리다이렉트
        
        mappings.put("/user/logout", new LogoutController());

        mappings.put("/user/view", new ViewUserController());        
        // mappings.put("/user/register/form", new ForwardController("/user/registerForm.jsp"));  // 아래의 요청으로 통합
        mappings.put("/user/register", new RegisterUserController());
        // mappings.put("/user/update/form", new UpdateUserController());	// 아래의 요청으로 통합
        //mappings.put("/user/update", new UpdateUserController());	
        mappings.put("/user/update", new UserSettingController());
        mappings.put("/user/view", new UserSettingController());
        
        mappings.put("/user/foodlog", new FoodlogController());
        
        
        // 그룹 즐겨찾기 페이지
        mappings.put("/favoritegroup", new FavoriteGroupPageController());
        mappings.put("/favoritegroup/list", new FavoriteGroupListController());
        mappings.put("/favoritegroup/create", new CreateFavoriteGroupController());
        mappings.put("/favoritegroup/edit", new EditFavoriteGroupController());
        mappings.put("/favoritegroup/delete", new DeleteFavoriteGroupController());
        AddFavoriteGroupMemberController addMemberController = new AddFavoriteGroupMemberController();
        mappings.put("/favoritegroup/create/addmember", addMemberController);
        mappings.put("/favoritegroup/edit/addmember", addMemberController);
        RemoveFavoriteGroupMemberController removeMemberController = new RemoveFavoriteGroupMemberController();
        mappings.put("/favoritegroup/create/removemember", removeMemberController);
        mappings.put("/favoritegroup/edit/removemember", removeMemberController);
        mappings.put("/group", new MakeGroupPageController());
        mappings.put("/group/favoritegrouplist", new ApplyMemberGroupController());
        mappings.put("/group/guestmember/link", new GuestLinkGroupController());
        Controller guestMember = new GuestMemberGroupController();
        mappings.put("/group/guestmember/", guestMember);
        mappings.put("/group/guestmember", guestMember);
        for (String kind : new String[] { "like", "hate" }) {
            String base = "/group/guestmember/" + kind;
            mappings.put(base, new GuestPreferenceListGroupController());
            mappings.put(base + "/add", new GuestPreferenceSearchGroupController());
            mappings.put(base + "/save", new GuestPreferenceAddGroupController());
            mappings.put(base + "/delete", new GuestPreferenceDeleteGroupController());
        }
        mappings.put("/group/addmember", new AddMemberController());
        mappings.put("/group/deletemember", new DeleteMemberGroupController());
        mappings.put("/group/makegroup", new ConfirmGroupController());
        mappings.put("/user/menu", new UsermenuPageController("/user/userMenu.jsp"));
        mappings.put("/main", new MainViewController());
        mappings.put("/recommend/result", new ResultRecommendationController());

        Controller likeList = new PreferenceController(true, Action.LIST);
        Controller hateList = new PreferenceController(false, Action.LIST);
        mappings.put("/like", likeList);
        mappings.put("/hate", hateList);
        mappings.put("/preference/like", likeList);
        mappings.put("/preference/quick", new QuickPreferenceController(QuickPreferenceController.Action.LIST));
        mappings.put("/preference/quick/like", new QuickPreferenceController(QuickPreferenceController.Action.LIKE));
        mappings.put("/preference/quick/hate", new QuickPreferenceController(QuickPreferenceController.Action.HATE));
        mappings.put("/preference/hate", hateList);
        mappings.put("/preference/like/add", new PreferenceController(true, Action.ADD));
        mappings.put("/preference/hate/add", new PreferenceController(false, Action.ADD));
        mappings.put("/preference/like/delete", new PreferenceController(true, Action.DELETE));
        mappings.put("/preference/hate/delete", new PreferenceController(false, Action.DELETE));

        mappings.put("/like/add", new PreferenceController(true, Action.SEARCH));
        mappings.put("/hate/add", new PreferenceController(false, Action.SEARCH));
        
        
        
        mappings.put("/food/search", new FoodSearchController());
        mappings.put("/food/detail", new FoodDetailController());
        mappings.put("/food/updatePage", new FoodUpdatePageController());
        mappings.put("/food/update", new UpdateFoodController());
        mappings.put("/food/delete", new FoodDeleteController());
        
        // 음식 추가 페이지 및 음식 등록
        mappings.put("/food/createPage", new FoodPageController());
        mappings.put("/food/create", new CreateFoodController());

        logger.info("Initialized Request Mapping!");
    }

    public Controller findController(String uri) {	
    	// 주어진 uri에 대응되는 controller 객체를 찾아 반환
    	return mappings.get(uri);
    }
    
    public Map.Entry<String, Controller> findRestController(String uri) {	
    	// uri 끝부분에 parameter 포함 가능
    	for (Map.Entry<String, Controller> entry : mappings.entrySet()) {    		
    		if (uri.startsWith(entry.getKey()))  
    			return entry;		// map entry를 반환
    	}
    	return null;
    }
}
