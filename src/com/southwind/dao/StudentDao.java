package com.southwind.dao;

import com.southwind.entity.Student;

import java.util.List;

/**
 * 学生数据访问接口，定义对 student 表的常用增删改查与业务查询操作。
 */
public interface StudentDao {
    /**
     * 查询所有学生（联表获取宿舍名称等展示字段）。
     * @return 学生列表
     */
    public List<Student> list();

    /**
     * 动态按 key/value 模糊查询学生（如 name/number）。
     * @param key 字段名（如 name、number）
     * @param value 模糊匹配值
     * @return 学生列表
     */
    public List<Student> search(String key,String value);

    /**
     * 保存学生记录。
     * @param student 学生实体
     * @return 受影响行数
     */
    public Integer save(Student student);

    /**
     * 按主键更新学生基础信息（不含状态）。
     * @param student 学生实体（需包含 id）
     * @return 受影响行数
     */
    public Integer update(Student student);

    /**
     * 按主键删除学生。
     * @param id 学生 ID
     * @return 受影响行数
     */
    public Integer delete(Integer id);

    /**
     * 根据宿舍 ID 查询该宿舍下所有学生的主键列表。
     * @param id 宿舍 ID
     * @return 学生 ID 列表
     */
    public List<Integer> findStudentIdByDormitoryId(Integer id);

    /**
     * 调整学生的宿舍归属。
     * @param studentId 学生 ID
     * @param dormitoryId 新宿舍 ID
     * @return 受影响行数
     */
    public Integer updateDorimtory(Integer studentId,Integer dormitoryId);

    /**
     * 查询处于“入住”状态且可被迁出的学生列表。
     * @return 学生列表
     */
    public List<Student> moveoutList();

    /**
     * 在“迁出”场景下按 key/value 模糊查询入住中的学生。
     * @param key 字段名（如 name、number）
     * @param value 模糊匹配值
     * @return 学生列表
     */
    public List<Student> searchForMoveout(String key,String value);

    /**
     * 将指定学生状态更新为“迁出”。
     * @param id 学生 ID
     * @return 受影响行数
     */
    public Integer updateStateById(Integer id);

    /**
     * 根据宿舍 ID 查询该宿舍下的学生（仅返回 id 与 name 等必要字段）。
     * @param id 宿舍 ID
     * @return 学生列表
     */
    public List<Student> findByDormitoryId(Integer id);
}
