package com.scali.filesize.entity;

/**
 * @Author:HE
 * @Date:Created in 20:55 2023/2/24
 * @Description:
 */
public class SelectValueByCondition extends pcseast_tree {
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getUser_group() {
        return user_group;
    }

    public void setUser_group(String user_group) {
        this.user_group = user_group;
    }

    private String username;
    private String comment;
    private String user_group;


}
