package com.southwind.entity;

/**
 * 学生实体，映射 student 表的核心信息。
 * 包含学号、姓名、性别、宿舍信息、状态与创建时间等字段。
 */
public class Student {
    /** 学生主键 ID */
    private Integer id;
    /** 学号/编号 */
    private String number;
    /** 学生姓名 */
    private String name;
    /** 性别（男/女） */
    private String gender;
    /** 宿舍 ID（外键，关联 dormitory.id） */
    private Integer dormitoryId;
    /** 宿舍名称（冗余展示字段） */
    private String dormitoryName;
    /** 状态（如：入住/迁出） */
    private String state;
    /** 创建日期（字符串形式存储，格式与来源由上层控制） */
    private String createDate;

    /**
     * 仅含 ID 与姓名的便捷构造，一般用于下拉选择等轻量场景。
     * @param id 学生 ID
     * @param name 姓名
     */
    public Student(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * 新增或更新时常用的构造（包含学号/姓名/性别/宿舍 ID）。
     * @param id 学生 ID
     * @param number 学号
     * @param name 姓名
     * @param gender 性别
     * @param dormitoryId 宿舍 ID
     */
    public Student(Integer id, String number, String name, String gender, Integer dormitoryId) {
        this.id = id;
        this.number = number;
        this.name = name;
        this.gender = gender;
        this.dormitoryId = dormitoryId;
    }

    /**
     * 新增学生时的构造（无 ID，由数据库自增生成）。
     * @param number 学号
     * @param name 姓名
     * @param gender 性别
     * @param dormitoryId 宿舍 ID
     */
    public Student(String number, String name, String gender, Integer dormitoryId) {
        this.number = number;
        this.name = name;
        this.gender = gender;
        this.dormitoryId = dormitoryId;
    }

    /**
     * 列表查询时常用的构造（包含宿舍名称与状态）。
     */
    public Student(Integer id, String number, String name, String gender, Integer dormitoryId, String dormitoryName, String state) {
        this.id = id;
        this.number = number;
        this.name = name;
        this.gender = gender;
        this.dormitoryId = dormitoryId;
        this.dormitoryName = dormitoryName;
        this.state = state;
    }

    /**
     * 列表查询时常用的构造（包含宿舍名称、状态与创建日期）。
     */
    public Student(Integer id, String number, String name, String gender, Integer dormitoryId, String dormitoryName, String state, String createDate) {
        this.id = id;
        this.number = number;
        this.name = name;
        this.gender = gender;
        this.dormitoryId = dormitoryId;
        this.dormitoryName = dormitoryName;
        this.state = state;
        this.createDate = createDate;
    }

    /** @return 学生 ID */
    public Integer getId() {
        return id;
    }

    /** @param id 学生 ID */
    public void setId(Integer id) {
        this.id = id;
    }

    /** @return 学号 */
    public String getNumber() {
        return number;
    }

    /** @param number 学号 */
    public void setNumber(String number) {
        this.number = number;
    }

    /** @return 姓名 */
    public String getName() {
        return name;
    }

    /** @param name 姓名 */
    public void setName(String name) {
        this.name = name;
    }

    /** @return 性别 */
    public String getGender() {
        return gender;
    }

    /** @param gender 性别 */
    public void setGender(String gender) {
        this.gender = gender;
    }

    /** @return 宿舍 ID */
    public Integer getDormitoryId() {
        return dormitoryId;
    }

    /** @param dormitoryId 宿舍 ID */
    public void setDormitoryId(Integer dormitoryId) {
        this.dormitoryId = dormitoryId;
    }

    /** @return 宿舍名称 */
    public String getDormitoryName() {
        return dormitoryName;
    }

    /** @param dormitoryName 宿舍名称 */
    public void setDormitoryName(String dormitoryName) {
        this.dormitoryName = dormitoryName;
    }

    /** @return 学生当前状态（入住/迁出） */
    public String getState() {
        return state;
    }

    /** @param state 学生当前状态（入住/迁出） */
    public void setState(String state) {
        this.state = state;
    }

    /** @return 创建日期字符串 */
    public String getCreateDate() {
        return createDate;
    }

    /** @param createDate 创建日期字符串 */
    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }
}
