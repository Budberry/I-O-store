import { useEffect, useState }
    from "react";

import api from "../api/axiosConfig";

function Products() {

    const [products,
        setProducts] =
        useState([]);

    useEffect(() => {

        api.get("/products")
            .then(response => {

                setProducts(
                    response.data
                );
            });

    }, []);

    return (

        <div>

            {
                products.map(product => (

                    <div
                        key={product.id}
                    >

                        <h3>
                            {product.name}
                        </h3>

                        <p>
                            ₹{product.price}
                        </p>

                    </div>

                ))
            }

        </div>
    );
}

export default Products;