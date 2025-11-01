package com.company.nntu_mentoring.security;

import com.company.nntu_mentoring.entity.Space;
import com.company.nntu_mentoring.entity.SpaceMembership;
import io.jmix.security.role.annotation.JpqlRowLevelPolicy;
import io.jmix.security.role.annotation.RowLevelRole;

@RowLevelRole(
        name = "StaffMember Row-Level Role",
        code = StaffMemberRowLevelRole.CODE
)
public interface StaffMemberRowLevelRole {
    String CODE = "staff-member-row-level-role";

//    /**
//     * Ограничение доступа к доскам (Space) для текущего пользователя.
//     * Доступ разрешен только к доскам, где пользователь является EXECUTOR (B) или OWNER (C).
//     */
//    @JpqlRowLevelPolicy(
//            entityClass = Space.class,
//            where = "exists (" +
//                    "select 1 from SpaceMembership sm " +
//                    "where sm.user.id = :current_user_id " +
//                    "and sm.space.id = {E}.id "
//                    + "and sm.contextRole in ('B','C')" +
//                    ")"
//    )
//    void space();
//
//    /**
//     * Ограничение доступа к членствам досок (SpaceMembership) для текущего пользователя.
//     * Доступ разрешен только к членствам, связанных с досками, где пользователь EXECUTOR или OWNER.
//     */
//    @JpqlRowLevelPolicy(
//            entityClass = SpaceMembership.class,
//            where = "exists (" +
//                    "select 1 from SpaceMembership sm " +
//                    "where sm.user.id = :current_user_id " +
//                    "and sm.space.id = {E}.space.id " +
//                    "and sm.contextRole in ('B','C')" +
//                    ")"
//    )
//    void spaceMembership();
}