package com.threadlocal.learning.order.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.util.StringUtils;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Table(name = "xyz_orders")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderEntity {

    @Id
//    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(nullable = false, length = 36, name = "id")
    private String id;

    @Column(nullable = false, name = "order_no")
    private String orderNo;

    @Column(name = "name", nullable = true)
    private String name;

    @Column(length = 36, name = "phone")
    private String phone;

    @Column(length = 36, name = "price")
    private String price;

    @Column(name = "created_time")
    @CreationTimestamp
    private Timestamp createdTime;

    @Column(name = "modified_time")
    @UpdateTimestamp
    private Timestamp modifiedTime;


    @PrePersist
    public void prePersist() {
        if (StringUtils.isEmpty(this.id)) {
            this.id = UUID.randomUUID().toString();
        } else {
            this.id = this.id.trim();
        }
    }
}
