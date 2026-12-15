import React, { useEffect, useState } from "react";
import { Grid, Header, Button, Divider } from "semantic-ui-react";
import { useNavigate } from "react-router-dom";
import { AgGridReact } from "ag-grid-react";
import "ag-grid-community/styles/ag-grid.css";
import "ag-grid-community/styles/ag-theme-alpine.css";
import axios from "axios";
import { BaseUrl, BaseUrlInvoice } from "../formcomponents/Constants";
import { userData } from "../store/userData";
import Swal from "sweetalert2";
const TourPackageList = () => {
  const navigate = useNavigate();

  const [rowData, setrowData] = useState([]);
  const userDetail = userData();

  useEffect(() => {
    getTourPackageList();
  }, []);

  const getTourPackageList = async () => {
    await axios
      .post(BaseUrl+'listTourPackage', {ssTourPackageId: 1})
      .then((res) => {
        console.log(res.data);
        setrowData(res.data)
      })
      .catch((error) => {
        console.log(error);
      });
  };
  const columnDefs = [
    { headerName: "Name", field: "customerName" },
    { headerName: "Invoice", field: "invoiceNumber" },
    { headerName: "Date", field: "tourDate" },
    { headerName: "Contact", field: "phoneNumber" },
    { headerName: "Room", field: "roomType" },
    { headerName: "Adult", field: "nofAdult" },
    { headerName: "Child", field: "nofChild" },
    { headerName: "Days", field: "nofDays" },
    { headerName: "Cost", field: "tourCost" },
    {
      headerName: "Edit",
      field: "ssTourPackageId",
      cellRendererFramework: (params) => (
        <div>
          <Button color="primary" onClick={() => actionButton(params)}>
            edit
          </Button>{" "}
          
        </div>
      ),
    },

    {
      headerName: "Delete",
      field: "ssTourPackageId",
      cellRendererFramework: (params) => (
        <div>
          
       
            <Button color="red" onClick={() => deleteItem(params)}>
              delete
            </Button>
         
        </div>
      ),
    },
  ]

  
  const deleteItem = (params) => {
    Swal.fire({
      title: "Are you sure?",
      text: "You won't be able to revert this!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#3085d6",
      cancelButtonColor: "#d33",
      confirmButtonText: "Yes, delete it!",
    }).then((result) => {
      if (result.isConfirmed) {
        // Swal.fire("Deleted!", "Your file has been deleted.", "success");
        axios
          .post(BaseUrl + "deleteTourPackage", {
            ssTourPackageId: params.data.ssTourPackageId,
          })
          .then((res) => {
            console.log(res.data);
            Swal.fire("Deleted!", "Data has been deleted.", "success");
            getTourPackageList();
          })
          .catch((error) => {
            console.log(error);
          });
      }
    });
  };
  const actionButton = (params) => {
    // console.log("Params", params.data);
    navigate(`/create-tour-package/${params.data.ssTourPackageId}`);
  };

  const defaultColDef = {
    sortable: true,
    editable: true,
    flex: 1,
    filter: true,
    floatingFilter: true,
  };
  return (
    <div>
      <Header dividing size="huge" as="h1">
        Tour Package List
      </Header>
      <Grid.Row>
        <Button
          color="primary"
          onClick={() => navigate(`/create-tour-package/null`)}
        >
          Create New
        </Button>
      </Grid.Row>
      <br />
      <Divider hidden /> <Divider />
      <div className="ag-theme-alpine" style={{ height: 600 }}>
        <AgGridReact
          rowData={rowData}
          columnDefs={columnDefs}
          defaultColDef={defaultColDef}
          pagination={true}
        ></AgGridReact>
      </div>
    </div>
  );
};

export default TourPackageList;
