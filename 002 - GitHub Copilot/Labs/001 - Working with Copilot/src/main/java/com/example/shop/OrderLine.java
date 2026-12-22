package com.example.shop;

public record OrderLine(String item, int quantity, int unitPriceCents) {
}
