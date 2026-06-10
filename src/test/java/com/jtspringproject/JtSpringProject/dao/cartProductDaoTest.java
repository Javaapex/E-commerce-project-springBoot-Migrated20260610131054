package com.jtspringproject.JtSpringProject.dao;

.jtspringproject.JtSpringProject.dao;

import com.jtspringproject.JtSpringProject.models.CartProduct;
import com.jtspringproject.JtSpringProject.models.Product;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class cartProductDaoTest {

    @Mock
    private SessionFactory sessionFactory;

    @InjectMocks
    private cartProductDao cartProductDao;

    @BeforeEach
    public void setup() {
        when(sessionFactory.getCurrentSession()).thenReturn(null);
    }

    @Test
    public void testAddCartProduct() {
        CartProduct cartProduct = new CartProduct();
        when(sessionFactory.getCurrentSession().save(any(CartProduct.class))).thenReturn(cartProduct);
        CartProduct result = cartProductDao.addCartProduct(cartProduct);
        assertEquals(cartProduct, result);
    }

    @Test
    public void testAddCartProductNull() {
        assertThrows(NullPointerException.class, () -> cartProductDao.addCartProduct(null));
    }

    @Test
    public void testGetCartProducts() {
        when(sessionFactory.getCurrentSession().createQuery("from CART_PRODUCT", CartProduct.class).list()).thenReturn(Collections.singletonList(new CartProduct()));
        List<CartProduct> result = cartProductDao.getCartProducts();
        assertEquals(1, result.size());
    }

    @Test
    public void testGetCartProductsEmpty() {
        when(sessionFactory.getCurrentSession().createQuery("from CART_PRODUCT", CartProduct.class).list()).thenReturn(Collections.emptyList());
        List<CartProduct> result = cartProductDao.getCartProducts();
        assertEquals(0, result.size());
    }

    @Test
    public void testGetProductByCartID() {
        when(sessionFactory.getCurrentSession().createNativeQuery("SELECT product_id FROM cart_product WHERE cart_id = :cart_id").setParameter("cart_id", 1).list()).thenReturn(Collections.singletonList(1));
        when(sessionFactory.getCurrentSession().createNativeQuery("SELECT * FROM product WHERE id IN (:product_ids)", Product.class).setParameterList("product_ids", Collections.singletonList(1)).list()).thenReturn(Collections.singletonList(new Product()));
        List<Product> result = cartProductDao.getProductByCartID(1);
        assertEquals(1, result.size());
    }

    @Test
    public void testGetProductByCartIDEmpty() {
        when(sessionFactory.getCurrentSession().createNativeQuery("SELECT product_id FROM cart_product WHERE cart_id = :cart_id").setParameter("cart_id", 1).list()).thenReturn(Collections.emptyList());
        List<Product> result = cartProductDao.getProductByCartID(1);
        assertEquals(0, result.size());
    }

    @Test
    public void testUpdateCartProduct() {
        CartProduct cartProduct = new CartProduct();
        cartProductDao.updateCartProduct(cartProduct);
        // No assertion needed as update is not expected to return anything
    }

    @Test
    public void testUpdateCartProductNull() {
        assertThrows(NullPointerException.class, () -> cartProductDao.updateCartProduct(null));
    }

    @Test
    public void testDeleteCartProduct() {
        CartProduct cartProduct = new CartProduct();
        cartProductDao.deleteCartProduct(cartProduct);
        // No assertion needed as delete is not expected to return anything
    }

    @Test
    public void testDeleteCartProductNull() {
        assertThrows(NullPointerException.class, () -> cartProductDao.deleteCartProduct(null));
    }
}