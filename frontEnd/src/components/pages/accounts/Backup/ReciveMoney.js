import React, { useEffect, useState } from "react";
import { Grid, Header, Divider, Table, label, Button } from "semantic-ui-react";
import { reduxForm, Field, FieldArray } from "redux-form";
import {
  renderTextField,
  spentAs,
  amountsAre,
  renderOptionField,
} from "../formcomponents";
import RecivedMoneyFieldArr from "./RecivedMoneyFieldArr";
import axios from "axios";
import { BaseUrlInvoice } from "../formcomponents/Constants";
import Swal from "sweetalert2";
import { useNavigate, useParams } from "react-router";
import { userData } from "../store/userData";
const ReciveMoney = (props) => {
  const { handleSubmit, pristine, reset, submitting } = props;
  const { id } = useParams();
  const navigate = useNavigate();
  const [userDetail, setuserDetail] = useState("");
  const [totalAmount, settotalAmount] = useState("");
  const [buttonDisable, setbuttonDisable] = useState(false);
  useEffect(() => {
    const userDetail = userData();

    setuserDetail(userDetail);

    if (id !== "null") {
      if (userDetail.userRole != 1) {
        setbuttonDisable(true);
      }
      getReciveMoneyDetails(id);
    }
  }, [totalAmount]);

  const getReciveMoneyDetails = (id) => {
    axios
      .post(BaseUrlInvoice + "accounts/getReceiveMoney", { receiveMoneyId: id })
      .then((res) => {
        console.log(res.data);
        preInitialForm(res.data);
      })
      .catch((error) => {
        console.log(error);
      });
  };
  const preInitialForm = (tempData) => {
    props.initialize({
      receivedAs: tempData.receivedAs,
      receivedFrom: tempData.receivedFrom,
      receivedOn: tempData.receivedOn,
      reference: tempData.reference,
      amountsAre: tempData.amountsAre,
      itemList: tempData.itemList,
      // itemList: [
      //   {
      //     itemName: "",
      //     itemDescription: "",
      //     itemQty: "",
      //     unitPrice: "",
      //     disPer: "",
      //     acccount: "",
      //     taxRate: "",
      //     region: "",
      //     amount: "",
      //   },
      //   {
      //     itemName: "",
      //     itemDescription: "",
      //     itemQty: "",
      //     unitPrice: "",
      //     disPer: "",
      //     acccount: "",
      //     taxRate: "",
      //     region: "",
      //     amount: "",
      //   },
      // ],
    });
    settotalAmount(tempData.totalAmount);
  };

  const sumbitForm = (values) => {
    //  console.log(values);

    axios
      .post(BaseUrlInvoice + "accounts/createReceiveMoney", values)
      .then((res) => {
        //console.log("res.data", res.data);
        if (res.data.errCode === 200) {
          Swal.fire("New Record Added");
          navigate(-1);
        }
      })
      .catch((error) => {
        console.log(error);
      });
  };
  return (
    <div>
      <Grid.Row>
        <Header dividing size="huge" as="h1">
          Receive Money
        </Header>
      </Grid.Row>
      <Divider hidden /> <Divider hidden />
      <Grid.Row>
        <Button type="submit" primary onClick={() => navigate(-1)}>
          Go Back
        </Button>
      </Grid.Row>
      <br />
      <Divider hidden />
      <Grid.Row>
        <Grid columns="seven">
          <Grid.Row>
            <Grid.Column>
              <Field
                name="receivedAs"
                label="Received As"
                options={spentAs}
                component={renderOptionField}
              />
            </Grid.Column>
            <Grid.Column>
              {" "}
              <Field
                name="receivedFrom"
                label="From"
                type="text"
                component={renderTextField}
              />
            </Grid.Column>
            <Grid.Column>
              {" "}
              <Field
                name="receivedOn"
                label="Date"
                type="date"
                component={renderTextField}
              />
            </Grid.Column>
            <Grid.Column>
              {" "}
              <Field
                name="reference"
                label="Reference"
                type="text"
                component={renderTextField}
              />
            </Grid.Column>
            <Grid.Column> </Grid.Column>
            <Grid.Column> </Grid.Column>
            <Grid.Column>
              <Field
                name="amountsAre"
                label="Amounts Are"
                options={amountsAre}
                component={renderOptionField}
              />
            </Grid.Column>
          </Grid.Row>
        </Grid>
      </Grid.Row>
      <Divider hidden /> <Divider hidden />
      {/* <Table fixed>
        <Table.Header>
          <Table.Row>
            <Table.HeaderCell>
              <Field
                name="receivedAs"
                label="Received As"
                type="text"
                component={renderTextField}
              />
            </Table.HeaderCell>
            <Table.HeaderCell>
              <Field
                name="receivedFrom"
                label="From"
                type="text"
                component={renderTextField}
              />
            </Table.HeaderCell>
            <Table.HeaderCell>
              {" "}
              <Field
                name="receivedOn"
                label="Date"
                type="date"
                component={renderTextField}
              />
            </Table.HeaderCell>
            <Table.HeaderCell>
              <Field
                name="Reference"
                label="reference"
                type="text"
                component={renderTextField}
              />
            </Table.HeaderCell>
            <Table.HeaderCell></Table.HeaderCell>
            <Table.HeaderCell></Table.HeaderCell>

            <Table.HeaderCell>
              {" "}
              <Field
                name="Amounts Are"
                label="amountsAre"
                type="text"
                component={renderTextField}
              />
            </Table.HeaderCell>
          </Table.Row>
        </Table.Header>
      </Table> */}
      <Table fixed>
        <Table.Body>
          <Table.Row>
            <Table.Cell className="two wide">
              {" "}
              <label>Item</label>
            </Table.Cell>
            <Table.Cell className="three wide">
              {" "}
              <label>Description</label>
            </Table.Cell>
            <Table.Cell className="one wide">
              <label>Qty</label>
            </Table.Cell>
            <Table.Cell className="one wide">
              <label>Unit Price</label>
            </Table.Cell>
            {/* <Table.Cell className="two wide">
              <label>Discount</label>
            </Table.Cell> */}
            <Table.Cell className="three wide">
              <label>Account</label>
            </Table.Cell>
            <Table.Cell className="two wide">
              <label>Tax Rate</label>
            </Table.Cell>
            <Table.Cell className="two wide">
              <label>Purchase</label>
            </Table.Cell>
            <Table.Cell className="two wide">
              <label>Amount AED</label>
            </Table.Cell>
            <Table.Cell className="one wide">
              <label></label>
            </Table.Cell>
          </Table.Row>
          <FieldArray
            name="itemList"
            totalAmountget={totalAmount}
            component={RecivedMoneyFieldArr}
          />
        </Table.Body>
      </Table>
      <Divider hidden />
      <Button
        type="submit"
        floated="right"
        positive
        disabled={buttonDisable}
        onClick={handleSubmit((values) =>
          sumbitForm({
            ...values,
            userId: userDetail.userId,
          })
        )}
      >
        Save
      </Button>
      <Button
        floated="right"
        negative
        disabled={pristine || submitting}
        onClick={reset}
      >
        Cancel
      </Button>
    </div>
  );
};

export default reduxForm({
  form: "ReciveMoney",
})(ReciveMoney);
