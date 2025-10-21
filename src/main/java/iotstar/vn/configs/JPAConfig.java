package iotstar.vn.configs;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAConfig {

    private static EntityManagerFactory factory;

    /**
     * Lấy một EntityManager để tương tác với cơ sở dữ liệu.
     * Sử dụng mẫu Singleton để đảm bảo EntityManagerFactory chỉ được tạo một lần duy nhất.
     * @return một instance của EntityManager.
     */
    public static EntityManager getEntityManager() {
        // Kiểm tra xem factory đã được khởi tạo hoặc đã bị đóng chưa
        if (factory == null || !factory.isOpen()) {
            // Nếu chưa, tạo mới. Đây là một tác vụ tốn kém và chỉ nên làm một lần.
            factory = Persistence.createEntityManagerFactory("my-mysql-pu");
        }
        // Trả về một EntityManager mới từ factory. Tác vụ này rất nhanh.
        return factory.createEntityManager();
    }

    /**
     * Đóng EntityManagerFactory khi ứng dụng dừng.
     * Việc này giúp giải phóng tất cả các tài nguyên, bao gồm cả các connection pool.
     */
    public static void shutdown() {
        if (factory != null && factory.isOpen()) {
            factory.close();
        }
    }
}
