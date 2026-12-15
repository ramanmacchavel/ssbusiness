import React, { useEffect, useState, useRef } from "react";
import { Header, Grid, Divider, Button } from "semantic-ui-react";
import { useNavigate } from "react-router";
import axios from "axios";
import { BaseUrlInvoice } from "../formcomponents/Constants";
import { AgGridReact } from "ag-grid-react";
import "ag-grid-community/styles/ag-grid.css";
import "ag-grid-community/styles/ag-theme-alpine.css";
import PdfFile from "./PdfFile";
import { useDispatch } from "react-redux";
import { addData } from "../reducer/pdfDataSlice";
import {
  Page,
  Text,
  View,
  Document,
  StyleSheet,
  PDFViewer,
  pdf,
  PDFDownloadLink,
} from "@react-pdf/renderer";
import * as FileSaver from "file-saver";
import * as XLSX from "xlsx";
import { userData } from "../store/userData";
const ListInvoice = () => {
  const disptch = useDispatch();
  const navigate = useNavigate();
  const createNew = () => {
    navigate("/new-invoice/null");
  };
  useEffect(() => {
    getinvoiceList();
  }, [disptch]);
  const userDetail = userData();
  const [rowData, setrowData] = useState(null);
  const getinvoiceList = () => {
    axios
      .post(BaseUrlInvoice + "accounts/listInvoice", { invNo: 1 })
      .then((res) => {
        console.log("Invoice List", res.data);

        setRecordForTable(res.data);
      })
      .catch((error) => {
        console.log(error);
      });
  };

  const setRecordForTable = (record) => {
    let tempRecord = [];
    let grandTotal = 0;
    for (let i = 0; i < record.length; i++) {
      let invoiceName = record[i].invoiceName,
        invoiceDate = record[i].invoiceDate,
        totalAmount = record[i].totalAmount;

      if (record[i].itemList) {
        for (let j = 0; j < record[i].itemList.length; j++) {
          tempRecord.push({
            invoiceDate: invoiceDate,
            invoiceName: invoiceName,
            itemName: record[i].itemList[j].itemName,
            itemDescription: record[i].itemList[j].itemDescription,
            itemQty: record[i].itemList[j].itemQty,
            unitPrice: record[i].itemList[j].unitPrice,
            taxRate: record[i].itemList[j].taxRate,
            disPer: record[i].itemList[j].disPer,
            amount: record[i].itemList[j].amount,
          });
        }
        grandTotal = Number(grandTotal) + Number(totalAmount);
        tempRecord.push({
          invoiceDate: "",
          invoiceName: "",
          itemName: "",
          itemDescription: "",
          itemQty: "",
          unitPrice: "",
          taxRate: "",
          disPer: "TOTAL",
          amount: totalAmount,
        });
      }
    }

    tempRecord.push({
      invoiceDate: "",
      invoiceName: "",
      itemName: "",
      itemDescription: "",
      itemQty: "",
      unitPrice: "",
      taxRate: "",
      disPer: "FINAL TOTAL",
      amount: grandTotal,
    });

    console.log("tempRecord", tempRecord);
    disptch(addData(tempRecord));

    setrowData(tempRecord);
  };
  const columnDefs = [
    { headerName: "Date ", field: "invoiceDate" },

    { headerName: "To", field: "invoiceName" },
    { headerName: "Item", field: "itemName" },
    { headerName: "Description", field: "itemDescription" },
    { headerName: "Quantity", field: "itemQty" },
    { headerName: "UnitPrice", field: "unitPrice" },
    { headerName: "Tax", field: "taxRate" },
    { headerName: "Discount", field: "disPer" },
    { headerName: "Amount", field: "amount" },
    // {
    //   headerName: "Actions",
    //   filter: false,
    //   field: "invoiceId",
    //   cellRendererFramework: (params) => (
    //     <div>
    //       <Button color="primary" onClick={() => actionButton(params)}>
    //         View{" "}
    //       </Button>
    //     </div>
    //   ),
    // },
  ];
  const actionButton = (params) => {
    console.log(params.data.dailyWorkId);
    navigate(`/new-invoice/${params.data.invoiceId}`);
    // history.push(
    //   `/attraction/attraction-creation/${params.data.attractionsId}`
    // ); /
  };

  const defaultColDef = {
    sortable: true,
    editable: true,
    flex: 1,
    filter: true,
    floatingFilter: true,
  };

  const fileType =
    "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=UTF-8";
  const fileExtension = ".xlsx";

  const exportToCSV = (csvData, fileName) => {
    const ws = XLSX.utils.json_to_sheet(csvData);
    const wb = { Sheets: { data: ws }, SheetNames: ["data"] };
    const excelBuffer = XLSX.write(wb, { bookType: "xlsx", type: "array" });
    const data = new Blob([excelBuffer], { type: fileType });
    FileSaver.saveAs(data, fileName + fileExtension);
  };

  return (
    <div>
      <Grid.Row>
        <Header dividing size="huge" as="h1">
          Invoice List
        </Header>
      </Grid.Row>
      <Divider hidden /> <Divider hidden />
      <Grid.Row>
        <div
          style={{
            display: "flex",
          }}
        >
          <Button type="submit" primary onClick={() => createNew()}>
            Create New
          </Button>

          {rowData !== null && (
            <Button
              color="primary"
              onClick={(e) => exportToCSV(rowData, "Invoice_List")}
            >
              Download CSV
            </Button>
          )}
        </div>
      </Grid.Row>
      <Divider hidden /> <Divider hidden />
      <Grid.Row>
        <div className="ag-theme-alpine" style={{ height: 600 }}>
          <AgGridReact
            rowData={rowData}
            columnDefs={columnDefs}
            defaultColDef={defaultColDef}
            pagination={true}
          ></AgGridReact>
        </div>
      </Grid.Row>
    </div>
  );
};

export default ListInvoice;
