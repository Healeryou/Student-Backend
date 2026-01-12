package com.example.demo.common;

import java.util.List;

public class PageResult<T> { // Changed from public to default
    private Integer total; // 总记录数
    private List<T> records; // 当前页数据

    public PageResult(Integer total, List<T> records) {
        this.total = total;
        this.records = records;
    }

    // getter/setter（前端需要获取 total 和 records）
    public Integer getTotal() { return total; }
    public void setTotal(Integer total) { this.total = total; }
    public List<T> getRecords() { return records; }
    public void setRecords(List<T> records) { this.records = records; }
}