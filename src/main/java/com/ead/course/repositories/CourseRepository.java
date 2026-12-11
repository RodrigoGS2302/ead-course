package com.ead.course.repositories;

import com.ead.course.moldels.CourseModel;
import com.ead.course.moldels.LessonModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.UUID;

public interface CourseRepository extends JpaRepository<CourseModel, UUID>,
                                          JpaSpecificationExecutor<CourseModel> {
}
