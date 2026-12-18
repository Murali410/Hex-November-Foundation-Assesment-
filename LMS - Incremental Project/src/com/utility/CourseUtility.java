package com.utility;

import com.dto.CourseDto;

import java.util.Comparator;

public class CourseUtility implements Comparator<CourseDto> {
    @Override
    public int compare(CourseDto o1, CourseDto o2) {
        return (int)(o1.fee()-o2.fee());
    }
}
