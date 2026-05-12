package com.hackathon.bt1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.hibernate.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
@EnableTransactionManagement
public class HibernateConfig {

    @Bean
    public LocalSessionFactoryBean sessionFactory(DataSource dataSource) {
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();
        sessionFactory.setDataSource(dataSource);
        sessionFactory.setPackagesToScan("com.pharmacy.entity");

        Properties props = new Properties();
        props.put("hibernate.dialect", "org.hibernate.dialect.MySQL8Dialect");
        props.put("hibernate.hbm2ddl.auto", "update");
        props.put("hibernate.show_sql", "true");
        props.put("hibernate.format_sql", "true");

        sessionFactory.setHibernateProperties(props);
        return sessionFactory;

//        Tại sao thiếu hibernate.dialect lại khiến Hibernate không khởi động?
//Hibernate cần biết cách dịch cú pháp SQL chuẩn sang cú pháp cụ thể của hệ quản trị cơ sở dữ liệu (MySQL, PostgreSQL, Oracle…). Nếu không có hibernate.dialect, Hibernate không thể sinh ra câu lệnh SQL phù hợp, dẫn đến lỗi "Hibernate Dialect must be explicitly set".
//
//Thuộc tính nào giúp Hibernate tự động tạo bảng từ Java Class?
//Thuộc tính hibernate.hbm2ddl.auto (ví dụ: update, create, create-drop) cho phép Hibernate tự động tạo hoặc cập nhật bảng dựa trên các entity class (như Medicines, Prescriptions).
    }
}

