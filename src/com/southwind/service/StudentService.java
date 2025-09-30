package com.southwind.service;

import com.southwind.entity.Student;

import java.util.List;

/**
 * 学生业务接口，封装与学生相关的业务流程（包括入住/迁出过程中的宿舍可用床位联动）。
 */
public interface StudentService {
    /**
     * 查询所有学生列表。
     */
    public List<Student> list();

    /**
     * 按 key/value 模糊检索学生；value 为空时返回全部。
     */
    public List<Student> search(String key,String value);

    /**
     * 新增学生并设置初始状态与创建日期，同时扣减目标宿舍可用床位。
     */
    public void save(Student student);

    /**
     * 更新学生信息；如果宿舍变更，将对原宿舍与新宿舍的可用床位进行 +1 / -1 联动调整。
     */
    public void update(Student student,Integer oldDormitoryId);

    /**
     * 删除学生，并对所在宿舍的可用床位 +1。
     */
    public void delete(Integer id,Integer dormitoryId);

    /**
     * 获取可迁出的学生列表（入住状态）。
     */
    public List<Student> moveoutList();

    /**
     * 在迁出场景下按 key/value 模糊搜索学生；value 为空时返回可迁出列表。
     */
    public List<Student> searchForMoveout(String key,String value);

    /**
     * 根据宿舍 ID 查询该宿舍的学生（常用于下拉联动）。
     */
    public List<Student> findByDormitoryId(Integer dormitoryId);
}
