package com.example.crud2.Repository;

import com.example.crud2.Model.Student;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepo extends JpaRepository<Student,Integer> {
    @Transactional
    @Modifying
    @Query(value="call crudsp(:actiontype,:id,:name,:age,:place)", nativeQuery = true)
    public void saveMethod(@Param("actiontype") String action, @Param("id")int id, @Param("name") String name, @Param("age") int age, @Param("place") String place);

    @Query(value = "call crudsp(:actiontype,0,null,0,null)",nativeQuery = true)
    public List<Student> findAllmethod(@Param("actiontype") String action);

    @Query(value="call crudsp(:actiontype,:id,null,0,null)",nativeQuery = true)
    public Student findbyIdMethod(@Param("actiontype") String action,@Param("id") int id);

    @Query(value="call crudsp(:actiontype:,:id,:name,:age,:place)",nativeQuery = true)
    public String updateMethod(@Param("actiontype") String action,@Param("name") String name,@Param("age") int age,@Param("place") String place);
    
    @Query(value="call crudsp(:actiontype,:id,null,0,null)",nativeQuery = true)
    public void deletebyIdMethod(@Param("actiontype") String action,@Param("id") int id);
}
