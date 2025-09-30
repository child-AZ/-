package com.southwind.service.impl;

import com.southwind.dao.DormitoryDao;
import com.southwind.dao.StudentDao;
import com.southwind.dao.impl.DormitoryDaoImpl;
import com.southwind.dao.impl.StudentDaoImpl;
import com.southwind.entity.Student;
import com.southwind.service.StudentService;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * 学生业务实现：负责学生增删改查，以及与宿舍可用床位的联动维护。
 */
public class StudentServiceImpl implements StudentService {

    private StudentDao studentDao = new StudentDaoImpl();
    private DormitoryDao dormitoryDao = new DormitoryDaoImpl();

    /**
     * 查询所有学生。
     */
    @Override
    public List<Student> list() {
        return this.studentDao.list();
    }

    /**
     * 模糊搜索；当 value 为空串时回退为全量列表。
     */
    @Override
    public List<Student> search(String key, String value) {
        if(value.equals("")) return this.studentDao.list();
        return this.studentDao.search(key, value);
    }

    /**
     * 新增学生：
     * 1) 初始化状态为“入住”，并写入创建日期；
     * 2) 保存学生；
     * 3) 目标宿舍可用床位 -1；
     * 任一步骤失败则抛出运行时异常以触发上层感知。
     */
    @Override
    public void save(Student student) {
        student.setState("入住");
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        student.setCreateDate(simpleDateFormat.format(date));
        Integer save = this.studentDao.save(student);
        Integer sub = this.dormitoryDao.subAvailable(student.getDormitoryId());
        if(save != 1 || sub != 1) throw new RuntimeException("添加学生信息失败");
    }

    /**
     * 更新学生：
     * 1) 更新学生基础信息；
     * 2) 原宿舍可用床位 +1，新宿舍可用床位 -1；
     * 任一步骤失败则抛出异常。
     */
    @Override
    public void update(Student student,Integer oldDormitoryId) {
        Integer update = this.studentDao.update(student);
        //原宿舍available+1，新宿舍available-1
        Integer dormitory1 = this.dormitoryDao.addAvailable(oldDormitoryId);
        Integer dormitory2 = this.dormitoryDao.subAvailable(student.getDormitoryId());
        if(update != 1 || dormitory1 != 1 || dormitory2 != 1) throw new RuntimeException("更新学生信息失败");
    }

    /**
     * 删除学生：删除成功后将其所在宿舍可用床位 +1。
     */
    @Override
    public void delete(Integer id, Integer dormitoryId) {
        Integer delete = this.studentDao.delete(id);
        Integer available = this.dormitoryDao.addAvailable(dormitoryId);
        if(delete != 1 || available != 1) throw new RuntimeException("删除学生信息失败");
    }

    /**
     * 获取处于“入住”状态且可迁出的学生列表。
     */
    @Override
    public List<Student> moveoutList() {
        return this.studentDao.moveoutList();
    }

    /**
     * 迁出场景下的模糊搜索；当 value 为空串时回退为可迁出列表。
     */
    @Override
    public List<Student> searchForMoveout(String key, String value) {
        if(value.equals("")) return this.studentDao.moveoutList();
        return this.studentDao.searchForMoveout(key, value);
    }

    /**
     * 根据宿舍 ID 查询学生，用于前端下拉联动等场景。
     */
    @Override
    public List<Student> findByDormitoryId(Integer dormitoryId) {
        return this.studentDao.findByDormitoryId(dormitoryId);
    }
}
