/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.discountappmvc;

import com.mycompany.discountappmvc.controller.OrderController;
import com.mycompany.discountappmvc.controller.ProductController;
import com.mycompany.discountappmvc.controller.UserController;
import com.mycompany.discountappmvc.model.order.OrderRepository;
import com.mycompany.discountappmvc.model.product.ProductRepository;
import com.mycompany.discountappmvc.model.user.UserRepository;
import com.mycompany.discountappmvc.view.OrderView;
import com.mycompany.discountappmvc.view.ProductView;
import com.mycompany.discountappmvc.view.UserView;

/**
 *
 * @author bpach
 */
public class DiscountAppMVC {

    public static void main(String[] args) {

        System.out.println("=== Bienvenido a Tienda Online ===");

        UserRepository modeloUser = new UserRepository();
        UserView vistaUser = new UserView();
        UserController controladorUser = new UserController(modeloUser, vistaUser);

        ProductRepository modeloProducto = new ProductRepository();
        ProductView vistaProducto = new ProductView();
        ProductController controladorProduct = new ProductController(modeloProducto, vistaProducto);

        OrderRepository modeloOrder = new OrderRepository();
        OrderView vistaOrder = new OrderView();
        OrderController controladorOrder = new OrderController(vistaOrder, modeloOrder, modeloProducto,
                modeloUser);

        boolean salirApp = true;
        do {
            boolean salir = controladorUser.iniciarMenuUser();
            if (salir) {
                salirApp = true;
                return;
            }

            boolean volverMenu = false;
            do {
                boolean volverUser = controladorProduct.iniciarMenuProducto();
                if (volverUser) {
                    continue;
                }

                boolean volverPedido = controladorOrder.iniciarMenuOrder();
                if (volverPedido) {
                    volverMenu = true;
                }
            } while (volverMenu);

        } while (salirApp);
    }
}
