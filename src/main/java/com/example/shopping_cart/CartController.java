package com.example.shopping_cart;

// Аннотации Spring Web для REST-контроллера и маршрутизации
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

// Указывает, что это REST-контроллер (все методы возвращают данные, а не HTML)
@RestController
// Общий путь для всех методов этого контроллера: /store/order
@RequestMapping("/store/order")
public class CartController {

    // Spring автоматически внедрит сюда CartService, привязанный к текущей сессии
    private final CartService cartService;

    // Конструктор для внедрения зависимости (единственный способ — гарантирует, что cartService не null)
    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // Обрабатывает GET-запрос вида:
    // http://localhost:8080/store/order/add?id=1&id=5&id=9
    // Spring сам соберёт все параметры "id" в список List<Integer>
    @GetMapping("/add")
    public String addItems(@RequestParam List<Integer> id) {
        cartService.addItems(id); // Передаём ID в сервис
        return "Added: " + id;    // Возвращаем подтверждение (можно и без этого — просто для удобства)
    }

    // Обрабатывает GET-запрос:
    // http://localhost:8080/store/order/get
    // Возвращает JSON-список вида: [1,5,9]
    @GetMapping("/get")
    public List<Integer> getItems() {
        return cartService.getItems(); // Возвращаем список товаров текущего пользователя
    }
}