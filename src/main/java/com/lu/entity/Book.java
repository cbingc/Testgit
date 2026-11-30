package com.lu.entity;

/**
 * 图书实体类：和数据库表 bookmp 对应
 * status 状态：0=可借阅，1=借阅中
 */
public class Book {

    private Integer id;      // 图书编号
    private String name;     // 图书名称
    private String author;   // 图书作者
    private String press;    // 出版社
    private Integer status;  // 状态

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getPress() {
        return press;
    }

    public void setPress(String press) {
        this.press = press;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", author='" + author + '\'' +
                ", press='" + press + '\'' +
                ", status=" + status +
                '}';
    }
}
