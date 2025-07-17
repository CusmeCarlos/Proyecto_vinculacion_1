package com.mindala.controller_general;

import com.Dashboard.Controlador.Interfaz_baseController;
import com.Dashboard.Controlador.SecondaryPresenter;
import com.Dashboard.Controlador.PrimaryPresenter;
import com.gluonhq.charm.glisten.afterburner.AppView;
import com.gluonhq.charm.glisten.afterburner.AppViewRegistry;
import com.gluonhq.charm.glisten.afterburner.Utils;
import com.gluonhq.charm.glisten.application.AppManager;
import com.gluonhq.charm.glisten.control.Avatar;
import com.gluonhq.charm.glisten.control.NavigationDrawer;
import com.gluonhq.charm.glisten.visual.MaterialDesignIcon;
import com.mindala.MIndala;
import javafx.scene.image.Image;
import java.util.Locale;
import static com.gluonhq.charm.glisten.afterburner.AppView.Flag.HOME_VIEW;
import static com.gluonhq.charm.glisten.afterburner.AppView.Flag.SHOW_IN_DRAWER;
import static com.gluonhq.charm.glisten.afterburner.AppView.Flag.SKIP_VIEW_STACK;
import com.Dashboard.Controlador.Login1Controller;


public class AppViewManager {

    public static final AppViewRegistry REGISTRY = new AppViewRegistry();
    public static final AppView INTERFAZ_BASE_VIEW = view("InterfazBase", Interfaz_baseController.class, MaterialDesignIcon.HOME, SHOW_IN_DRAWER);

    private static AppView view(String title, Class<?> presenterClass, MaterialDesignIcon menuIcon, AppView.Flag... flags ) {
        return REGISTRY.createView(name(presenterClass), title, presenterClass, menuIcon, flags);
    }

    private static String name(Class<?> presenterClass) {
        return presenterClass.getSimpleName().toUpperCase(Locale.ROOT).replace("PRESENTER", "");
    }
    
    public static void registerViewsAndDrawer() {
        for (AppView view : REGISTRY.getViews()) {
            view.registerView();
        }
    //    NavigationDrawer.Header header = new NavigationDrawer.Header("Gluon Application",
    //            "Multi View Project",
    //            new Avatar(21, new Image(MIndala.class.getResourceAsStream("/icon.png"))));

    //    Utils.buildDrawer(AppManager.getInstance().getDrawer(), header, REGISTRY.getViews()); 
    }
}
