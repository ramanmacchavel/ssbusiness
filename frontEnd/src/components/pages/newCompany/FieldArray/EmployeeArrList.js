import React, { useEffect, useState } from "react";
import { Grid, Button, Label } from "semantic-ui-react";
import { Field, change } from "redux-form";
import { renderTextField, renderRadioField } from "../../formcomponents";
import ImageFileUploadFileId from "../../formcomponents/ImageFileUploadFileId";
import ImageUploadField from "../../formcomponents/ImageUploadField";
import { ImageUrl } from "../../formcomponents/Constants";
import pdfIcon from "./pdfIcon.jpeg";
import { useParams } from "react-router-dom";

const EmployeeArrList = ({
  fields,
  imageList,
  companyData,
  meta: { touched, error, submitFailed },
}) => {
  const { urlId, id } = useParams();
  useEffect(() => {
    // if (urlId === "null" && id === "null") {
    //   fields.push();
    // }
    // fields.push();
    if (fields.length < 1) {
      fields.push(); // Only push an empty field if none exist
    }
  }, [imageList]);

  const handleClick = (event, url) => {
    // 👇️ refers to the image element
    window.open(url, "_blank", "noopener,noreferrer");
  };

  const [fileCount, setFileCount] = useState(1);
  // Local state to track whether "Passport Returned" is selected for each item
  // Local state to track whether "Passport Returned" is selected for each item
  const [passportReturnedState, setPassportReturnedState] = useState({});

  // Handle change of "Passport Returned" radio button
  const handlePassportReturnedChange = (index, value) => {
    setPassportReturnedState((prevState) => ({
      ...prevState,
      [index]: value,
    }));

    // Update the Redux store using the "change" function
    change(`${fields.name}[${index}].passportReturned`, value);
    change(`${fields.name}[${index}].passportReturnedDate`, ""); // Reset "Passport Return Date" field if "No" is selected
  };
  const [passportTakenState, setPassportTakenState] = useState({});

  const handlePassportTakenChange = (index, value) => {
    setPassportTakenState((prevState) => ({
      ...prevState,
      [index]: value,
    }));

    // Update the Redux store using the "change" function
    change(`${fields.name}[${index}].passportTakenDate`, value);
    change(`${fields.name}[${index}].passportTakenDate`, ""); // Reset "Passport Return Date" field if "No" is selected
    if (!value) {
      change(`${fields.name}[${index}].passportTakenDate`, "");
    }
  };
  return (
    <ul>
      <Grid columns={6}>
        {fields.map((item, index) => (
          <>
            <Grid.Row>
              <Grid.Column>
                <Field
                  name={`${item}.employeeName`}
                  type="text"
                  component={renderTextField}
                  label="Name"
                />
              </Grid.Column>
              <Grid.Column>
                <Field
                  name={`${item}.employeePosition`}
                  type="text"
                  component={renderTextField}
                  label="Position"
                />
              </Grid.Column>
              <Grid.Column>
                <label style={{}}>Passport With Us</label>
                <div
                  style={{
                    display: "flex",
                    marginTop: "20px",
                  }}
                >
                  <Field
                    name={`${item}.passportWithUs`} // Replace with your actual field name
                    component={renderRadioField}
                    radioValue={true} // Replace with the value you want when this radio is selected
                    label="Yes" // Replace with the label for the radio
                    onChange={() => handlePassportTakenChange(index, true)}
                  />{" "}
                  <Field
                    name={`${item}.passportWithUs`}
                    component={renderRadioField}
                    radioValue={false}
                    label="No"
                    onChange={() => handlePassportTakenChange(index, false)}
                  />
                </div>
              </Grid.Column>

              <React.Fragment>
                <Grid.Column>
                  {passportTakenState[index] && (
                    <Field
                      name={`${item}.passportTakenDate`}
                      type="date"
                      component={renderTextField}
                      label="Passport Taken Date"
                    />
                  )}
                </Grid.Column>
              </React.Fragment>

              <Grid.Column>
                <label style={{}}>Passport Returned</label>
                <div
                  style={{
                    display: "flex",
                    marginTop: "20px",
                  }}
                >
                  <Field
                    name={`${item}.passportReturned`} // Replace with your actual field name
                    component={renderRadioField}
                    radioValue={true} // Replace with the value you want when this radio is selected
                    label="Yes" // Replace with the label for the radio
                    onChange={() => handlePassportReturnedChange(index, true)}
                  />{" "}
                  <Field
                    name={`${item}.passportReturned`}
                    component={renderRadioField}
                    radioValue={false}
                    label="No"
                    onChange={() => handlePassportReturnedChange(index, false)}
                  />
                </div>
              </Grid.Column>
              <Grid.Column>
                {passportReturnedState[index] && (
                  <Field
                    name={`${item}.passportTakenDate`}
                    type="date"
                    component={renderTextField}
                    label="Passport Taken Date"
                  />
                )}
              </Grid.Column>
            </Grid.Row>
            <Grid.Row>
              <Grid.Column>
                <Field
                  name={`${item}.employeeFileId`}
                  type="file"
                  component={ImageUploadField}
                  label="File"
                />
                {imageList != "" &&
                  imageList.map((itemimg) => {
                    const employeeFileId = fields.get(index)
                      ? fields.get(index).employeeFileId
                      : "";
                    return (
                      <>
                        {employeeFileId == itemimg.fileStorageId && (
                          <Button
                            style={{
                              padding: "5px",
                              marginTop: "5px",
                            }}
                            type="button"
                            positive
                            floated="right"
                            onClick={(event) =>
                              handleClick(event, ImageUrl + itemimg.fileName)
                            }
                          >
                            Download PDF
                          </Button>
                        )}
                      </>
                    );
                  })}
              </Grid.Column>
              <Grid.Column>
                <Field
                  name={`${item}.employeeFileId2`}
                  type="file"
                  component={ImageUploadField}
                  label="File"
                />
                {imageList != "" &&
                  imageList.map((itemimg) => {
                    const employeeFileId = fields.get(index)
                      ? fields.get(index).employeeFileId2
                      : "";

                    return (
                      <>
                        {employeeFileId == itemimg.fileStorageId && (
                          <Button
                            style={{
                              padding: "5px",
                              marginTop: "5px",
                            }}
                            type="button"
                            positive
                            floated="right"
                            onClick={(event) =>
                              handleClick(event, ImageUrl + itemimg.fileName)
                            }
                          >
                            Download PDF
                          </Button>
                        )}
                      </>
                    );
                  })}
              </Grid.Column>
              <Grid.Column>
                <Field
                  name={`${item}.employeeFileId3`}
                  type="file"
                  component={ImageUploadField}
                  label="File"
                />
                {imageList != "" &&
                  imageList.map((itemimg) => {
                    const employeeFileId = fields.get(index)
                      ? fields.get(index).employeeFileId3
                      : "";

                    return (
                      <>
                        {employeeFileId == itemimg.fileStorageId && (
                          <Button
                            style={{
                              padding: "5px",
                            }}
                            type="button"
                            positive
                            floated="right"
                            onClick={(event) =>
                              handleClick(event, ImageUrl + itemimg.fileName)
                            }
                          >
                            Download PDF
                          </Button>
                        )}
                      </>
                    );
                  })}
              </Grid.Column>
              <Grid.Column>
                <Field
                  name={`${item}.employeeFileId4`}
                  type="file"
                  component={ImageUploadField}
                  label="File"
                />
                {imageList != "" &&
                  imageList.map((itemimg) => {
                    const employeeFileId = fields.get(index)
                      ? fields.get(index).employeeFileId4
                      : "";

                    return (
                      <>
                        {employeeFileId == itemimg.fileStorageId && (
                          <Button
                            style={{
                              padding: "5px",
                            }}
                            type="button"
                            positive
                            floated="right"
                            onClick={(event) =>
                              handleClick(event, ImageUrl + itemimg.fileName)
                            }
                          >
                            Download PDF
                          </Button>
                        )}
                      </>
                    );
                  })}
              </Grid.Column>
              <Grid.Column>
                {" "}
                <Field
                  name={`${item}.employeeFileId5`}
                  type="file"
                  component={ImageUploadField}
                  label="File"
                />
                {imageList != "" &&
                  imageList.map((itemimg) => {
                    const employeeFileId = fields.get(index)
                      ? fields.get(index).employeeFileId5
                      : "";

                    return (
                      <>
                        {employeeFileId == itemimg.fileStorageId && (
                          <Button
                            style={{
                              padding: "5px",
                              marginTop: "5px",
                            }}
                            type="button"
                            positive
                            floated="right"
                            onClick={(event) =>
                              handleClick(event, ImageUrl + itemimg.fileName)
                            }
                          >
                            Download PDF
                          </Button>
                        )}
                      </>
                    );
                  })}
              </Grid.Column>
              <Grid.Column></Grid.Column>
            </Grid.Row>
            <Grid.Row>
              <Grid.Column></Grid.Column>
              <Grid.Column></Grid.Column>
              <Grid.Column></Grid.Column>
              <Grid.Column></Grid.Column>
              <Grid.Column>
                {" "}
                <li key={index} style={{ listStyleType: "none" }}>
                  <Button
                    type="button"
                    floated="right"
                    negative
                    onClick={() => fields.remove(index)}
                  >
                    X
                  </Button>
                  {fields.length - 1 === index && (
                    <Button
                      type="button"
                      positive
                      floated="right"
                      onClick={() => fields.push({})}
                    >
                      Add
                    </Button>
                  )}
                </li>
              </Grid.Column>
              <Grid.Column></Grid.Column>
            </Grid.Row>
            {(touched || submitFailed) && error && <span>{error}</span>}
          </>
        ))}
      </Grid>
    </ul>
  );
};
export default EmployeeArrList;
