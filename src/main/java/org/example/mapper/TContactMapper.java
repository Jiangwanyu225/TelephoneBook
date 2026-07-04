package org.example.mapper;

import org.example.domain.TContact;

/**
* @author 33230
* @description 针对表【t_contact】的数据库操作Mapper
* @createDate 2026-07-04 10:51:12
* @Entity org.example.domain.TContact
*/
public interface TContactMapper {

    int deleteByPrimaryKey(Long id);

    int insert(TContact record);

    int insertSelective(TContact record);

    TContact selectByPrimaryKey(Long id);

    int updateByPrimaryKeySelective(TContact record);

    int updateByPrimaryKey(TContact record);

}
