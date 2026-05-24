import React, { useState } from 'react';
import axios from 'axios';
import './EditProduct.css';

const EditProduct = ({
    title,
    urlImage,
    description,
    price,
    onUpdateProduct
}) => {

    const [product, setProduct] = useState({
        title,
        urlImage,
        description,
        price
    });

    const token = sessionStorage.getItem('token');

    const handleChange = (e) => {
        const { name, value } = e.target;

        setProduct((prev) => ({
            ...prev,
            [name]: value
        }));
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            const response = await axios.put(
                `http://localhost:8080/products/update`,
                product,
                { headers: { Authorization: `Basic ${token}` } }
            );

            onUpdateProduct(response.data); // IMPORTANT
        } catch (error) {
            console.error(error);
        }
    };

    return (
            <form onSubmit={handleSubmit} className="FormContainer">

                <h2>Edit Product</h2>

                <label className="edit-label">Image URL</label>
                <input
                    type="text"
                    name="urlImage"
                    value={product.urlImage}
                    onChange={handleChange}
                    className="edit-input"
                />

                <label className="edit-label">Description</label>
                <textarea
                    name="description"
                    value={product.description}
                    onChange={handleChange}
                    className="edit-textarea"
                />

                <label className="edit-label">Price</label>
                <input
                    type="number"
                    name="price"
                    value={product.price}
                    onChange={handleChange}
                    className="edit-input"
                />

                <button type="submit" className="update-button">
                    Update Product
                </button>

            </form>
        );
};

export default EditProduct;