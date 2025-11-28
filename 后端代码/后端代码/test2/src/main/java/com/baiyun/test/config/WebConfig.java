//package com.baiyun.test.config;
//
//import com.baiyun.test.interceptor.LoginCheckInterceptor;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.cors.CorsConfiguration;
//import org.springframework.web.cors.CorsConfigurationSource;
//import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;
//import org.springframework.web.filter.CorsFilter;
//import org.springframework.web.servlet.config.annotation.CorsRegistry;
//import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
//@Configuration //配置类
//public class WebConfig implements WebMvcConfigurer {
////    public void addCorsMappings(CorsRegistry registry) {
////        registry.addMapping("/**")
////                .allowedOrigins("https://shixun.yukie.top","*")  // 允许访问的域
////                .allowedMethods("GET", "POST", "PUT", "DELETE")  // 允许的请求方法
////                .allowedHeaders("Authorization", "Content-Type")  // 允许的请求头
////                .allowCredentials(true);  // 是否发送cookie
////    }
//@Override
//public void addCorsMappings(CorsRegistry registry) {
//    registry.addMapping("/**")
//            .allowedOrigins("*")  // 允许访问的域
//            .allowedMethods("GET", "POST", "PUT", "DELETE")  // 允许的请求方法
//            .allowedHeaders("Authorization", "Content-Type")  // 允许的请求头
//            .allowCredentials(false);  // 是否发送cookie
//}
//    private static final long MAX_AGE = 24 * 60 * 60;
//    @Bean
//    public CorsFilter corsFilter() {
//        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
//        CorsConfiguration corsConfiguration = new CorsConfiguration();
//        corsConfiguration.addAllowedOrigin("*"); // 1 设置访问源地址
//        corsConfiguration.addAllowedHeader("*"); // 2 设置访问源请求头
//        corsConfiguration.addAllowedMethod("*"); // 3 设置访问源请求方法
//        corsConfiguration.setMaxAge(MAX_AGE);
//        source.registerCorsConfiguration("/**", corsConfiguration); // 4 对接口配置跨域设置
//        return new CorsFilter((source);
//    }
//    @Autowired
//    private LoginCheckInterceptor loginCheckInterceptor;
//
//    @Override
//    public void addInterceptors(InterceptorRegistry registry) {
//        registry.addInterceptor(loginCheckInterceptor)
//        .addPathPatterns("/**")
//        .excludePathPatterns("/login","/index.html","/js/**","/css/**","/fonts/**","/img/**","/api/teacherSelect/**");
//    }
//
//}
