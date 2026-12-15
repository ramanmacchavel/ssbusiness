import React, { useEffect } from "react";
import { BaseUrl } from "../formcomponents/Constants";
import axios from "axios";
const CompanyList = () => {
  useEffect(() => {
    ///listCompany
    axios
      .get(BaseUrl + "listCompany")
      .then((res) => {
        console.log("res", res.data);
      })
      .catch((error) => {
        console.log(error);
      });
  }, []);
  return (
    <div>
      <p>Company List</p>
    </div>
  );
};

export default CompanyList;
