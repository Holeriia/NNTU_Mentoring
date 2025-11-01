package com.company.nntu_mentoring.app;

import com.company.nntu_mentoring.entity.Space;
import com.company.nntu_mentoring.entity.User;
import io.jmix.core.DataManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private DataManager dataManager;

    /**
     * Переназначает все пространства пользователя на администратора
     * без удаления самого пользователя.
     */
    @Transactional
    public void reassignSpaces(User user) {
        // Находим администратора
        User admin = dataManager.load(User.class)
                .query("select u from User u where u.username = :username")
                .parameter("username", "admin")
                .one();

        // Загружаем все Space, где owner = пользователь
        List<Space> spaces = dataManager.load(Space.class)
                .query("select s from Space_ s where s.owner.id = :ownerId")
                .parameter("ownerId", user.getId())
                .list();

        // Меняем владельца
        for (Space space : spaces) {
            space.setOwner(admin);
        }

        // Сохраняем все измененные пространства
        dataManager.saveAll(spaces);
    }
}
