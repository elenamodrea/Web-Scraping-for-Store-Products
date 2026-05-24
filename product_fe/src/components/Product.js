import React, { useState } from "react";
import axios from "axios";
import UpgradeIcon from '@mui/icons-material/Upgrade';
import RemoveCircleIcon from '@mui/icons-material/RemoveCircle';
import "./Product.css";

const Product = ({
    id,
    title,
    urlImage,
    description,
    price,
    priceInRon,
    exchangeRate,
    onSelectProduct,
    onDeleteProduct,
}) => {
    const token = sessionStorage.getItem("token");

    const handleEdit = () => {
        onSelectProduct(title);
    };

    const handleDelete = async (e) => {
        e.stopPropagation();

        try {
            await axios.delete(
                `http://localhost:8080/products/delete/${id}`,
                {
                    headers: { Authorization: `Basic ${token}` },
                }
            );

            onDeleteProduct(id);
        } catch (error) {
            console.error(error);
        }
    };
    console.log(urlImage)
    return (
        <div className="product">
            <div className="ticket">
                <img
                    src={urlImage}
                    alt="product"
                    className="ticket-image"
                />

                <div className="ticket-content">
                    <div className="title">{title}</div>
                    <div className="description">
                        {description && description.length > 40
                            ? description.substring(0, 40) + "..."
                            : description}
                    </div>
                    <div className="price">${price}</div>
                    <div className="price">RON {priceInRon.toFixed(2)}</div>
                    <div className="price">
                        Exchange rate: {exchangeRate}
                    </div>

                    <button onClick={handleEdit} className="icon-button">
                        <UpgradeIcon />
                    </button>
                    <button onClick={handleDelete} className="delete-button">
                        <RemoveCircleIcon />
                    </button>
                </div>
            </div>
        </div>
    );
};

export default Product;