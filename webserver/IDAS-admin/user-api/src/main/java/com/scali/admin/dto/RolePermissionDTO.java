package com.scali.admin.dto;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;
//获取角色id；权限表和对应菜单
@Data
@Accessors(chain = true)
public class RolePermissionDTO {
    private Long roleId;
    private List<Long> permissionIds;
    private Long menuId;
}
