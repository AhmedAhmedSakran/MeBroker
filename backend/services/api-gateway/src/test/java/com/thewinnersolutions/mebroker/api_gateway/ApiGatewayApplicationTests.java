// يجب أن يكون لديك ملف اختبار مشابه لهذا
package com.thewinnersolutions.mebroker.api_gateway;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;
import org.junit.jupiter.api.Test; // أو استخدم JUnit 4 حسب التكوين

@SpringBootTest
@TestPropertySource(properties = {
        // قم بتحديد الخصائص المطلوبة لـ JwtService مباشرة هنا
        "jwt.secret=THIS_IS_A_TEST_SECRET_KEY_FOR_TESTS_ONLY_123456789ABCDEFGHIJ",
        "jwt.issuer=mebroker-test",
        // قم بتعطيل Eureka Client كما فعلنا في الـ YML
        "eureka.client.enabled=false"
})
class ApiGatewayApplicationTests {

    @Test
    void contextLoads() {
        // هذا الاختبار يهدف فقط إلى التأكد من أن سياق التطبيق يبدأ دون أخطاء
    }

}