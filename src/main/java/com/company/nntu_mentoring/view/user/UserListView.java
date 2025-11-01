package com.company.nntu_mentoring.view.user;

import com.company.nntu_mentoring.app.UserService;
import com.company.nntu_mentoring.entity.User;
import com.company.nntu_mentoring.view.main.MainView;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.action.list.RemoveAction;
import io.jmix.flowui.component.grid.DataGrid;
import io.jmix.flowui.kit.component.button.JmixButton;
import io.jmix.flowui.view.*;
import org.springframework.beans.factory.annotation.Autowired;

@Route(value = "users", layout = MainView.class)
@ViewController("User.list")
@ViewDescriptor("user-list-view.xml")
@LookupComponent("usersDataGrid")
@DialogMode(width = "64em")
public class UserListView extends StandardListView<User> {

    @Autowired
    private UserService userService;

    @ViewComponent
    private DataGrid<User> usersDataGrid;

    /**
     * При нажатии на кнопку "Удалить пользователя":
     * 1. Владельцем ространств, которыми владеет удаляемый пользователь, становится админ;
     * 2. Удаляется пользователь
     */
    @Subscribe(id = "removeButton", subject = "clickListener")
    public void changeOwner(final ClickEvent<JmixButton> event) {
        User selectedUser = usersDataGrid.getSingleSelectedItem();
        if (selectedUser != null) {
            // Сначала переназначаем владельца
            userService.reassignSpaces(selectedUser);

            // Затем вызываем стандартное удаление через RemoveAction
            RemoveAction<User> removeAction = (RemoveAction<User>) usersDataGrid.getAction("remove");
            if (removeAction != null) {
                removeAction.execute();
            }
        }
    }

}