import axios from "axios";
import React, { useEffect, useState } from "react";
import { Grid, Header, Divider } from "semantic-ui-react";
import { BaseUrl } from "../formcomponents/Constants";
import { AgGridReact } from "ag-grid-react";
import "ag-grid-community/styles/ag-grid.css";
import "ag-grid-community/styles/ag-theme-alpine.css";
const ListExpanse = () => {
  useEffect(() => {
    getTransactionList();
  }, []);
  const [rowData, setrowData] = useState(null);
  const getTransactionList = () => {
    axios
      .get(BaseUrl + "listTransaction")
      .then((res) => {
        console.log(res.data);
        setRecordForTable(res.data);
      })
      .catch((error) => {
        console.log(error);
      });
  };

  const setRecordForTable = (record) => {
    const tempRecord = record.map(
      ({
        transationId,
        transactionNumber,
        transDate,
        balance,
        credit,
        debit,
        particulars,
      }) => ({
        transationId: transationId,
        transactionNumber: transactionNumber,
        transDate: transDate,
        balance: balance,
        credit: credit,
        debit: debit,
        particulars: particulars,
      })
    );
    setrowData(tempRecord);
  };

  const columnDefs = [
    { headerName: "Trans-Number ", field: "transactionNumber" },

    { headerName: "Date", field: "transDate" },
    { headerName: "Credit", field: "credit" },
    { headerName: "Debit", field: "debit" },
    { headerName: "Balance", field: "balance" },
    { headerName: "Particulars", field: "particulars" },
  ];
  const defaultColDef = {
    sortable: true,
    editable: true,
    flex: 1,
    filter: true,
    floatingFilter: true,
  };
  return (
    <div>
      <Grid.Row>
        <Header dividing size="huge" as="h1">
          Expense List
        </Header>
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

export default ListExpanse;
