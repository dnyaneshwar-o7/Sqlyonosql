package com.example.SqltoNosql.repo;

import com.example.SqltoNosql.models.Student;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StudentRepository extends MongoRepository<Student,Integer>{


}
