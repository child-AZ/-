package com.southwind.service.impl;

import com.southwind.dao.DormitoryDao;
import com.southwind.dao.StudentDao;
import com.southwind.dao.impl.DormitoryDaoImpl;
import com.southwind.dao.impl.StudentDaoImpl;
import com.southwind.entity.Dormitory;
import com.southwind.service.DormitoryService;

import java.util.List;

/**
 * 宿舍业务实现：提供宿舍的增删改查、可用宿舍查询，以及按楼宇查询等能力。
 */
public class DormitoryServiceImpl implements DormitoryService {

    private DormitoryDao dormitoryDao = new DormitoryDaoImpl();
    private StudentDao studentDao = new StudentDaoImpl();

    /**
     * 查询可入住的宿舍列表（available > 0）。
     */
    @Override
    public List<Dormitory> availableList() {
        return this.dormitoryDao.availableList();
    }

    /**
     * 查询全部宿舍。
     */
    @Override
    public List<Dormitory> list() {
        return this.dormitoryDao.list();
    }

    /**
     * 按 key/value 模糊搜索宿舍；value 为空串时回退为全量列表。
     */
    @Override
    public List<Dormitory> search(String key, String value) {
        if(value.equals("")) return this.dormitoryDao.list();
        return this.dormitoryDao.search(key, value);
    }

    /**
     * 新增宿舍。
     */
    @Override
    public void save(Dormitory dormitory) {
        Integer save = this.dormitoryDao.save(dormitory);
        if(save != 1) throw new RuntimeException("添加宿舍信息失败");
    }

    /**
     * 更新宿舍信息。
     */
    @Override
    public void update(Dormitory dormitory) {
        Integer update = this.dormitoryDao.update(dormitory);
        if(update != 1) throw new RuntimeException("更新宿舍信息失败");
    }

    /**
     * 删除宿舍：
     * 1) 查询该宿舍下所有学生；
     * 2) 为每位学生寻找一个可入住的宿舍（availableId）；
     * 3) 更新学生的宿舍归属，并扣减新宿舍的可用床位；
     * 4) 全部学生迁移完成后删除宿舍；任一步骤失败则抛出异常。
     */
    @Override
    public void delete(Integer id) {
        List<Integer> studentIdList = this.studentDao.findStudentIdByDormitoryId(id);
        for (Integer studentId : studentIdList) {
            Integer availableId = this.dormitoryDao.availableId();
            Integer updateDorimtory = this.studentDao.updateDorimtory(studentId, availableId);
            Integer subAvailable = this.dormitoryDao.subAvailable(availableId);
            if(updateDorimtory != 1 || subAvailable != 1) throw new RuntimeException("学生更换宿舍失败");
        }
        Integer delete = this.dormitoryDao.deleteById(id);
        if(delete != 1) throw new RuntimeException("删除宿舍信息失败");
    }

    /**
     * 按楼宇查询宿舍列表。
     */
    @Override
    public List<Dormitory> findByBuildingId(Integer buildingId) {
        return this.dormitoryDao.findByBuildingId(buildingId);
    }
}
