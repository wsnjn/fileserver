# Spring Boot 文件服务器

这是一个基于Spring Boot的文件服务器，提供文件上传、下载和列表查看功能。

## 功能特性

- 文件上传接口
- 文件列表查看接口
- 文件下载接口
- 静态资源访问
- CORS跨域支持

## API接口

### 1. 文件上传
- **URL**: `POST /api/upload`
- **参数**: `file` (MultipartFile)
- **返回**: 
```json
{
  "url": "http://39.108.142.250:8088/uploads/1700000000000_filename.jpg"
}
```

### 2. 文件列表
- **URL**: `GET /api/files`
- **返回**: 
```json
[
  {
    "name": "1700000000000_filename.jpg",
    "size": 1024000,
    "lastModified": 1700000000000,
    "url": "http://39.108.142.250:8088/uploads/1700000000000_filename.jpg"
  }
]
```

### 3. 文件下载
- **URL**: `GET /api/download/{fileName}`
- **参数**: `fileName` (路径参数)
- **返回**: 文件流

### 4. 直接访问文件
- **URL**: `GET /uploads/{fileName}`
- **说明**: 通过静态资源配置直接访问文件

## 配置说明

- 服务端口: 8088
- 文件上传目录: `/www/uploads/`
- 最大文件大小: 10MB
- CORS配置: 允许所有来源跨域访问

## 运行方式

1. 编译项目:
```bash
mvn clean compile
```

2. 运行项目:
```bash
mvn spring-boot:run
```

3. 打包部署:
```bash
mvn clean package
java -jar target/file-server-1.0.0.jar
```

## 注意事项

1. 确保上传目录 `/www/uploads/` 存在且有写权限
2. 对外访问URL中的IP地址需要根据实际部署环境修改
