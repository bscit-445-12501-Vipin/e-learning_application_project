package com.r4mika.ready4studyadminpannel.Models;

public class SubCategoryModel {

    private  String categoryName,key;

    public SubCategoryModel() {
    }

    public SubCategoryModel(String categoryName, String key) {
        this.categoryName = categoryName;
        this.key = key;
    }

    public SubCategoryModel(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }
}
