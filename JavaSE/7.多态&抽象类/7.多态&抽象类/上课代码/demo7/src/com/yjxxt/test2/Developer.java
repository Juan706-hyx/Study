package com.yjxxt.test2;

public class Developer extends Person{
    private String language;

    public Developer() {
    }

    public Developer(String name, int age, char sex, String language) {
        super(name, age, sex);
        this.language = language;
    }
    @Override
    public void work() {
        System.out.println("在写字楼中吹着空调，悠闲地敲着代码");
    }
    public void learn(){
        System.out.println("学习最新的AI大模型技术，提高开发效率");
    }


    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }
}
