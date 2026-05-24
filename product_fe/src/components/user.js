import React, { useEffect, useRef, useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";
import { Button, TextField, Typography } from "@material-ui/core";
import { Navbar } from "reactstrap";
import SearchIcon from "@mui/icons-material/Search";
import UploadFileIcon from "@mui/icons-material/UploadFile";
import Product from "./Product.js";
import EditProduct from "./editProduct.js";

import "./User.css";

const User = () => {
    const navigate = useNavigate();

    const [products, setProducts] = useState([]);
    const [filteredProducts, setFilteredProducts] = useState([]);

    const [isEditProductFormOpen, setIsEditProductFormOpen] = useState(false);

    const [pdfFile, setPdfFile] = useState(null);

    const fileInputRef = useRef(null);

    const [selectProductData, setSelectProductData] = useState({
        title: "",
        urlImage: "",
        description: "",
        price: 0,
        priceInRon: 0,
        exchangeRate: 0,
        id: 0,
    });

    const token = sessionStorage.getItem("token");

    const fetchProducts = async () => {
        try {
            const response = await axios.get(
                "http://localhost:8080/products/fetchAll",
                {
                    headers: { Authorization: `Basic ${token}` },
                }
            );

            setProducts(response.data);
            setFilteredProducts(response.data);
        } catch (error) {
            console.error("Error fetching products:", error);
        }
    };

    useEffect(() => {
        if (!sessionStorage.getItem("token")) {
            navigate("/login");
        }

        fetchProducts();
        const interval = setInterval(() => {
            fetchProducts();
        }, 5 * 60 * 1000);

        return () => clearInterval(interval);
    }, []);
    const handleSearch = (value) => {
        const filtered = products.filter((p) =>
            p.title.toLowerCase().includes(value.toLowerCase())
        );

        setFilteredProducts(filtered);
    };

    const handleSearchInputChange = (e) => {
        handleSearch(e.target.value);
    };

    const handleProductClick = (title) => {
        const product = products.find((p) => p.title === title);

        if (product) {
            setSelectProductData(product);
            setIsEditProductFormOpen(true);
        }
    };

    const updateProductData = async () => {
        await fetchProducts();
        setIsEditProductFormOpen(false);
    };

    const deleteProductById = (id) => {
        setProducts((prev) => prev.filter((p) => p.id !== id));
        setFilteredProducts((prev) => prev.filter((p) => p.id !== id));
    };

    const handleLogout = () => {
        sessionStorage.removeItem("token");
        navigate("/login");
    };

    const handleOpenFilePicker = () => {
        fileInputRef.current.click();
    };

    const handleFileChange = (e) => {
        const file = e.target.files[0];
        setPdfFile(file);
    };

    const uploadPdf = async () => {
        if (!pdfFile) {
            console.log("No file selected!");
            return;
        }

        const formData = new FormData();
        formData.append("file", pdfFile);

        try {
            const response = await axios.post(
                "http://localhost:8080/pdf/upload",
                formData,
                {
                    responseType: "blob",
                    headers: {
                        "Content-Type": "multipart/form-data",
                    },
                }
            );

            const url = window.URL.createObjectURL(new Blob([response.data]));

            const link = document.createElement("a");
            link.href = url;
            link.setAttribute("download", "file.csv");

            document.body.appendChild(link);
            link.click();
            link.remove();
        } catch (error) {
            console.error("Upload failed:", error);
        }
    };

    return (
        <div className="page-container">

            <Navbar expand="md" className="custom-navbar">
                <div className="navbar-row">
                    <div className="center-group">
                        <TextField
                            type="text"
                            onChange={handleSearchInputChange}
                            placeholder="Search"
                            inputProps={{ style: { color: "white" } }}
                        />
                        <SearchIcon style={{ color: "white", cursor: "pointer" }} />
                    </div>
                    <div className="right-group">
                        <Button className="button-style" onClick={handleLogout}>
                            Logout
                        </Button>
                        <Button className="button-style" onClick={handleOpenFilePicker}>
                            <UploadFileIcon />
                        </Button>
                        <Button className="button-style" onClick={uploadPdf}>
                            Upload CSV
                        </Button>
                        <input
                            type="file"
                            accept="application/pdf"
                            ref={fileInputRef}
                            style={{ display: "none" }}
                            onChange={handleFileChange}
                        />
                    </div>

                </div>
            </Navbar>
            {!isEditProductFormOpen && (
                <div className="product-list">
                    {filteredProducts.map((product, index) => (
                        <Product
                            key={index}
                            id={product.id}
                            title={product.title}
                            urlImage={product.urlImage}
                            description={product.description}
                            price={product.price}
                            priceInRon={product.priceInRon}
                            exchangeRate={product.exchangeRate}
                            onSelectProduct={handleProductClick}
                            onDeleteProduct={deleteProductById}
                        />
                    ))}
                </div>
            )}
            {isEditProductFormOpen && (
                <div className="edit-overlay">
                    <div className="edit-form-container">
                        <EditProduct
                            title={selectProductData.title}
                            urlImage={selectProductData.urlImage}
                            description={selectProductData.description}
                            price={selectProductData.price}
                            onUpdateProduct={updateProductData}
                        />
                    </div>
                </div>
            )}
        </div>
    );
};

export default User;