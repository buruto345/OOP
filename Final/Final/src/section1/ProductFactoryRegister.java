package section1;

import java.util.HashMap;
import java.util.Map;

public class ProductFactoryRegister {
    private static Map<String, ProductFactory> registry;
    

    static{
        registry = new HashMap<>();
        registry.put("medicine", new MedicineFactory());
        registry.put("toy", new ToyFactory());
    }

    public static void register(String type, ProductFactory factory) {
        registry.put(type.toLowerCase(), factory);
    }

    public static ProductFactory get(String type) {
        // Lấy ra factory tương ứng với OBject muốn tạo
        ProductFactory factory = registry.get(type.toLowerCase());
        return factory;
    }
}
