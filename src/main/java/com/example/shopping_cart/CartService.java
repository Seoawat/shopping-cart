package com.example.shopping_cart;

// Аннотации Spring для управления жизненным циклом бина
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.stereotype.Service;

import java.util.List;

// Помечаем класс как Spring-сервис — он будет управляться Spring'ом
@Service
// Указываем, что для КАЖДОГО пользователя (HTTP-сессии) создаётся СВОЙ экземпляр этого сервиса
// proxyMode = TARGET_CLASS — нужно, чтобы Spring правильно внедрил такой "сессионный" бин в контроллер
@Scope(value = "session", proxyMode = ScopedProxyMode.TARGET_CLASS)
public class CartService {

    // У каждого пользователя своя корзина
    private final Cart cart = new Cart();

    // Добавляет переданные ID товаров в корзину текущего пользователя
    public void addItems(List<Integer> ids) {
        cart.addItems(ids); // Делегируем работу объекту Cart
    }

    // Возвращает список ID товаров из корзины текущего пользователя
    public List<Integer> getItems() {
        return cart.getItems(); // Возвращаем копию, чтобы корзину нельзя было случайно испортить
    }
}