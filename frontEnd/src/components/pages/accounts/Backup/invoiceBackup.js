import React, { useEffect, useState } from "react";
import { Field } from "redux-form";
import { renderTextField, renderTextFieldPreValue } from "../formcomponents";
import { Table, Button } from "semantic-ui-react";
const NewInvoivceFieldArr = ({
  fields,
  totalAmountSum,
  itemCategory,
  meta: { touched, error, submitFailed },
}) => {
  const [total, setTotal] = useState([]);
  const [taxRate, settaxRate] = useState([]);
  const [finalAmount, setFinalAmount] = useState([]);
  const [unitPrice, setUnitPrice] = useState([]);
  const [quantity, setQuantity] = useState([]);
  const [discount, setDiscount] = useState([]);
  const [totalAmount, setTotalAmount] = useState();

  const calculateTotal = (index, label, value) => {
    if (label === "quantity") {
      setQuantity((prevQuantity) => {
        const newQuantity = [...prevQuantity];
        newQuantity[index] = value;
        return newQuantity;
      });
    } else if (label === "unitPrice") {
      setUnitPrice((prevUnitPrice) => {
        const newUnitPrice = [...prevUnitPrice];
        newUnitPrice[index] = value;
        return newUnitPrice;
      });
    } else if (label === "discount") {
      setDiscount((prevDiscount) => {
        const newDiscount = [...prevDiscount];
        newDiscount[index] = value;
        return newDiscount;
      });
    } else if (label === "taxRate") {
      settaxRate((prevtaxRate) => {
        const newTaxRate = [...prevtaxRate];
        newTaxRate[index] = value;
        return newTaxRate;
      });
    }
  };

  useEffect(() => {
    const tempTotal = quantity.map((qty, index) => {
      const price = unitPrice[index] || 0;
      return qty * price;
    });

    setTotal(tempTotal);
  }, [quantity, unitPrice]);

  useEffect(() => {
    const calculatedFinalAmount = total.map((amount, index) => {
      const disc = discount[index] || 0;
      const tax = taxRate[index] || 0;
      // const taxAmount = amount * (tax / 100);

      return Number(amount) - Number(disc) + Number(tax);
    });

    const sum = calculatedFinalAmount.reduce(
      (accumulator, value) => accumulator + value,
      0
    );
    setTotalAmount(sum);
    setFinalAmount(calculatedFinalAmount);
  }, [total, discount, taxRate]);

  useEffect(() => {}, [finalAmount]);
  return (
    <>
      {/* <p>{itemCategory}</p> */}

      {fields.map((item, index) => (
        <Table.Row>
          <Table.Cell className="two wide" key={index}>
            {" "}
            <Field
              name={`${item}.itemName`}
              type="text"
              component={renderTextField}
            />{" "}
          </Table.Cell>
          <Table.Cell className="three wide">
            {" "}
            <Field
              name={`${item}.itemDescription`}
              type="text"
              component={renderTextField}
            />{" "}
          </Table.Cell>
          <Table.Cell className="one wide">
            {" "}
            <Field
              name={`${item}.itemQty`}
              type="text"
              onChange={(e) =>
                calculateTotal(index, "quantity", e.target.value)
              }
              component={renderTextField}
            />{" "}
          </Table.Cell>
          <Table.Cell className="one wide">
            {" "}
            <Field
              name={`${item}.unitPrice`}
              type="text"
              onChange={(e) =>
                calculateTotal(index, "unitPrice", e.target.value)
              }
              component={renderTextField}
            />{" "}
          </Table.Cell>
          <Table.Cell className="two wide">
            {" "}
            <Field
              name={`${item}.disPer`}
              type="text"
              onChange={(e) =>
                calculateTotal(index, "discount", e.target.value)
              }
              component={renderTextField}
            />{" "}
          </Table.Cell>
          "{" "}
          <Table.Cell className="two wide">
            {" "}
            <Field
              name={`${item}.acccount`}
              type="text"
              component={renderTextField}
            />{" "}
          </Table.Cell>
          <Table.Cell className="two wide">
            {" "}
            <Field
              name={`${item}.taxRate`}
              type="text"
              onChange={(e) => calculateTotal(index, "taxRate", e.target.value)}
              component={renderTextField}
            />{" "}
          </Table.Cell>
          <Table.Cell className="two wide">
            {" "}
            <Field
              name={`${item}.region`}
              type="text"
              component={renderTextField}
            />{" "}
          </Table.Cell>
          "
          <Table.Cell className="two wide">
            {" "}
            <Field
              name={`${item}.amount`}
              type="text"
              fieldValue={finalAmount[index] || 0}
              component={renderTextFieldPreValue}
            />{" "}
          </Table.Cell>
          <Table.Cell className="one wide">
            <Button
              type="button"
              floated="left"
              negative
              onClick={() => fields.remove(index)}
            >
              X
            </Button>
          </Table.Cell>
        </Table.Row>
      ))}

      {totalAmountSum !== "" ? (
        <Button
          type="button"
          positive
          floated="left"
          onClick={() => fields.push({})}
        >
          Add More
        </Button>
      ) : (
        ""
      )}

      <Table.Row>
        <Table.Cell className="three wide"></Table.Cell>

        <Table.Cell className="three wide"></Table.Cell>
        <Table.Cell className="three wide"></Table.Cell>
        <Table.Cell className="three wide"></Table.Cell>
        <Table.Cell className="three wide"></Table.Cell>
        <Table.Cell className="three wide"></Table.Cell>
        <Table.Cell className="four wide"></Table.Cell>
        <Table.Cell className="three wide">
          <h3>Total</h3>
        </Table.Cell>
        <Table.Cell className="two wide">
          {totalAmountSum === "" ? totalAmount : totalAmountSum}
        </Table.Cell>
        <Table.Cell className="one wide"></Table.Cell>
      </Table.Row>
    </>
  );
};

export default NewInvoivceFieldArr;
