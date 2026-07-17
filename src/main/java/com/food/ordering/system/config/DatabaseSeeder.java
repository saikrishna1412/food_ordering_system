package com.food.ordering.system.config;

import com.food.ordering.system.entity.MenuItem;
import com.food.ordering.system.entity.Restaurant;
import com.food.ordering.system.entity.User;
import com.food.ordering.system.repository.MenuItemRepository;
import com.food.ordering.system.repository.RestaurantRepository;
import com.food.ordering.system.repository.UserRepository;
import com.food.ordering.system.security.PasswordEncoderUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DatabaseSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private PasswordEncoderUtil passwordEncoderUtil;

    @Override
    public void run(String... args) throws Exception {
        // Only seed if no users exist in database
        if (userRepository.count() == 0) {
            System.out.println("========== Database is empty! Seeding default data... ==========");

            // 1. Create Default Users
            User admin = new User(
                    "admin",
                    passwordEncoderUtil.encode("admin123"),
                    "admin@bitebuddy.com",
                    "ADMIN",
                    "BiteBuddy Administrator",
                    "Headquarters, Tech District",
                    "1-800-ADMIN"
            );

            User customer = new User(
                    "customer",
                    passwordEncoderUtil.encode("customer123"),
                    "customer@bitebuddy.com",
                    "CUSTOMER",
                    "John Doe",
                    "123 Main Street, New York, NY 10001",
                    "+15551234567"
            );

            userRepository.saveAll(Arrays.asList(admin, customer));
            System.out.println("-> Seeded Users: 'admin' (password: admin123) and 'customer' (password: customer123)");

            // 2. Seed Restaurant 1: Burger Bistro
            Restaurant burgerBistro = new Restaurant(
                    "Burger Bistro",
                    "Gourmet flame-grilled burgers, crispy golden fries, and premium thick milkshakes.",
                    "Burgers",
                    "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=600&auto=format&fit=crop&q=80",
                    4.7,
                    20,
                    49.00
            );
            Restaurant r1 = restaurantRepository.save(burgerBistro);

            menuItemRepository.saveAll(Arrays.asList(
                    new MenuItem(r1, "Classic Cheeseburger", "Flame-grilled beef patty, cheddar, lettuce, tomato, and bistro sauce on a brioche bun.", 249.00, "https://images.unsplash.com/photo-1550547660-d9450f859349?w=600&auto=format&fit=crop&q=80", "Burgers", true),
                    new MenuItem(r1, "BBQ Bacon Burger", "Cheddar cheeseburger loaded with applewood smoked bacon, crispy onion rings, and tangy BBQ sauce.", 299.00, "https://images.unsplash.com/photo-1586190848861-99aa4a171e90?w=600&auto=format&fit=crop&q=80", "Burgers", true),
                    new MenuItem(r1, "Crispy Onion Rings", "Thick-cut sweet onions battered and fried to crispy golden perfection.", 129.00, "https://images.unsplash.com/photo-1639024471283-2bc7b3c6a267?w=600&auto=format&fit=crop&q=80", "Sides", true),
                    new MenuItem(r1, "Chocolate Milkshake", "Rich chocolate ice cream blended with whole milk, topped with whipped cream and chocolate drizzle.", 149.00, "https://images.unsplash.com/photo-1572490122747-3968b75cc699?w=600&auto=format&fit=crop&q=80", "Drinks", true)
            ));

            // 3. Seed Restaurant 2: Bella Italia
            Restaurant bellaItalia = new Restaurant(
                    "Bella Italia",
                    "Authentic stone-baked neapolitan pizzas, fresh handmade pastas, and classic Italian desserts.",
                    "Italian",
                    "https://images.unsplash.com/photo-1555396273-367ea4eb4db5?w=600&auto=format&fit=crop&q=80",
                    4.5,
                    35,
                    59.00
            );
            Restaurant r2 = restaurantRepository.save(bellaItalia);

            menuItemRepository.saveAll(Arrays.asList(
                    new MenuItem(r2, "Margherita Pizza", "San Marzano tomatoes, fresh buffalo mozzarella, fresh basil, and extra virgin olive oil.", 349.00, "https://images.unsplash.com/photo-1604068549290-dea0e4a305ca?w=600&auto=format&fit=crop&q=80", "Pizzas", true),
                    new MenuItem(r2, "Fettuccine Alfredo", "Fresh fettuccine pasta tossed in a rich, creamy parmigiano-reggiano and butter sauce.", 399.00, "https://images.unsplash.com/photo-1645112411341-6c4fd023714a?w=600&auto=format&fit=crop&q=80", "Pasta", true),
                    new MenuItem(r2, "Garlic Bread", "Warm toasted baguette brushed with garlic herb butter and baked with melted mozzarella.", 119.00, "https://images.unsplash.com/photo-1573140247632-f8fd74997d5c?w=600&auto=format&fit=crop&q=80", "Sides", true),
                    new MenuItem(r2, "Tiramisu", "Layered espresso-dipped ladyfingers and creamy mascarpone, dusted with cocoa powder.", 199.00, "https://images.unsplash.com/photo-1571877227200-a0d98ea607e9?w=600&auto=format&fit=crop&q=80", "Desserts", true)
            ));

            // 4. Seed Restaurant 3: Wok & Roll
            Restaurant wokRoll = new Restaurant(
                    "Wok & Roll",
                    "Flavorful stir-fries, traditional noodle dishes, and fresh hand-rolled appetizers.",
                    "Asian",
                    "https://images.unsplash.com/photo-1512058564366-18510be2db19?w=600&auto=format&fit=crop&q=80",
                    4.6,
                    25,
                    39.00
            );
            Restaurant r3 = restaurantRepository.save(wokRoll);

            menuItemRepository.saveAll(Arrays.asList(
                    new MenuItem(r3, "Chicken Pad Thai", "Stir-fried rice noodles with chicken, eggs, bean sprouts, crushed peanuts, and lime in tamarind sauce.", 299.00, "https://images.unsplash.com/photo-1626804475315-865c50c0556e?w=600&auto=format&fit=crop&q=80", "Noodles", true),
                    new MenuItem(r3, "Sweet & Sour Chicken", "Crispy chicken breast chunks, bell peppers, pineapples, and onions tossed in classic sweet and sour sauce.", 329.00, "https://images.unsplash.com/photo-1525755662778-989d0524087e?w=600&auto=format&fit=crop&q=80", "Main Course", true),
                    new MenuItem(r3, "Vegetable Spring Rolls", "Crispy fried spring rolls packed with shredded cabbage, carrots, and glass noodles, served with sweet chili sauce.", 149.00, "https://images.unsplash.com/photo-1544025162-d76694265947?w=600&auto=format&fit=crop&q=80", "Appetizers", true),
                    new MenuItem(r3, "Jasmine Green Tea", "Freshly brewed warm and fragrant organic green tea.", 79.00, "https://images.unsplash.com/photo-1597481499750-3e6b22637e12?w=600&auto=format&fit=crop&q=80", "Drinks", true)
            ));

            System.out.println("-> Seeded Restaurants: Burger Bistro, Bella Italia, Wok & Roll");
            System.out.println("========== Database Seeding Completed Successfully! ==========");
        } else {
            System.out.println("-> Users already exist. Skipping database seeding.");
        }
    }
}
