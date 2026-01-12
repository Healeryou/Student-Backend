package com.example.demo.service.student;

import com.example.demo.entity.SignConfig;
import com.example.demo.mapper.SignConfigMapper;
import com.example.demo.mapper.SignRecordMapper; // 新增导入
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 签到配置业务逻辑层（依赖注解式 Mapper）
 */
@Service
public class SignConfigService {

    @Autowired
    private SignConfigMapper signConfigMapper;

    @Autowired
    private SignRecordMapper signRecordMapper; // 新增注入

    /**
     * 获取当前有效的签到配置（今天+在签到时间范围内）
     * @return 有效配置（无则返回 null）
     */
    public List<SignConfig> getAllConfigs() {
        return signConfigMapper.selectAllConfigs().stream()
                // 补充每个配置的签到人数统计
                .map(config -> {
                    config.setSignCount(signRecordMapper.countBySignId(config.getId()));
                    return config;
                })
                .collect(Collectors.toList());
    }

    /**
     * 获取所有当前有效的签到配置（今天+在签到时间范围内）
     * @return 有效配置列表
     */
//    public List<SignConfig> getAllCurrentValidConfigs() {
//        LocalDateTime now = LocalDateTime.now();
//
//        return signConfigMapper.selectAllConfigs().stream()
//                // 过滤当前时间在配置时间范围内的所有配置
//                .filter(config -> now.isAfter(config.getStartTime()) && now.isBefore(config.getEndTime()))
//                // 补充每个配置的签到人数统计
//                .map(config -> {
//                    config.setSignCount(signRecordMapper.countBySignId(config.getId()));
//                    return config;
//                })
//                .collect(Collectors.toList()); // 收集为List返回
//    }

    /**
     * 根据 ID 查询签到配置（供签到记录服务校验使用）
     */
    public Optional<SignConfig> getConfigById(Integer id) {
        if (id == null) {
            return Optional.empty();
        }
        SignConfig config = signConfigMapper.selectById(id);
        return Optional.ofNullable(config);
    }
}
