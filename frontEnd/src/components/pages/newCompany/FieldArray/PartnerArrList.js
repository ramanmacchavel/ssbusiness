import React, { useEffect } from "react";
import { Grid, Button } from "semantic-ui-react";
import { Field } from "redux-form";
import { renderTextField, renderOptionField } from "../../formcomponents";
import { ImageUrl } from "../../formcomponents/Constants";
import ImageUploadField from "../../formcomponents/ImageUploadField";
import pdfIcon from "./pdfIcon.jpeg";
import { useParams } from "react-router-dom";
const PartnerArrList = ({
  fields,
  imageList,
  companyData,
  meta: { touched, error, submitFailed },
}) => {
  const { urlId, id } = useParams();
  useEffect(() => {
    // fields.push();
    if (fields.length === 0) {
      fields.push({}); // Add an empty field if none exist
    }
  }, [imageList, fields]);
  const handleClick = (event, url) => {
    // 👇️ refers to the image element
    window.open(url, "_blank", "noopener,noreferrer");
  };

  const roles = [
    { text: "Partner", value: "Partner" },
    { text: "Manager", value: "Manager" },
  ];
  return (
    <ul>
      <Grid columns={6}>
        {fields.map((item, index) => (
          <Grid.Row key={index}>
            <Grid.Column>
              <Field
                name={`${item}.partnerName`}
                type="text"
                component={renderTextField}
                label="Partner Name"
              />
            </Grid.Column>
            <Grid.Column>
              <Field
                name={`${item}.partnerPosition`}
                options={roles}
                component={renderOptionField}
                label="Position"
              />
            </Grid.Column>
            <Grid.Column>
              <Field
                name={`${item}.partnerPercentage`}
                type="text"
                component={renderTextField}
                label="Percentage"
              />{" "}
            </Grid.Column>

            <Grid.Column>
              {" "}
              <Field
                name={`${item}.nationality`}
                type="text"
                component={renderTextField}
                label="Nationality"
              />{" "}
            </Grid.Column>
            <Grid.Column>
              <br />
              <Field
                name={`${item}.partnerFileId`}
                type="file"
                component={ImageUploadField}
                label="File"
              />

              {imageList !== "" &&
                imageList.map((itemimg) => {
                  const partnerFileId = fields.get(index)
                    ? fields.get(index).partnerFileId
                    : "";
                  return (
                    <div>
                      {partnerFileId == itemimg.fileStorageId && (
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
                    </div>
                  );
                })}
            </Grid.Column>

            <Grid.Column>
              <li
                key={index}
                style={{ listStyleType: "none", marginTop: "25px" }}
              >
                <div></div>
                <div>
                  <Button
                    type="button"
                    floated="right"
                    negative
                    onClick={() => fields.remove(index)}
                  >
                    X
                  </Button>
                </div>
                <div>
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
                </div>
              </li>
            </Grid.Column>
          </Grid.Row>
        ))}
      </Grid>
      {/* <Grid columns={3}>
        {fields.map((item, index) => (
          <Grid.Row columns={3}>
            <Grid.Column>
              <Field
                name={`${item}.partnerName`}
                type="text"
                component={renderTextField}
                label="Partner Name"
              />
              <Field
                name={`${item}.partnerPosition`}
                options={roles}
                component={renderOptionField}
                label="Position"
              />
            </Grid.Column>

            <Grid.Column>
              {" "}
              <Field
                name={`${item}.nationality`}
                type="text"
                component={renderTextField}
                label="Nationality"
              />{" "}
              <Field
                name={`${item}.partnerPercentage`}
                type="text"
                component={renderTextField}
                label="Percentage"
              />{" "}
              <div
                style={{
                  marginTop: "10px",
                }}
              >
                <Field
                  name={`${item}.partnerFileId`}
                  type="file"
                  component={ImageFileUploadFileId}
                  label="File"
                />
              </div>
            </Grid.Column>
            <Grid.Column>
              {imageList != "" &&
                imageList.map((itemimg) => {
                  const partnerFileId = fields.get(index).partnerFileId;
                  return (
                    <>
                      {partnerFileId == itemimg.fileStorageId && (
                        <Button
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
              <br />
            </Grid.Column>
          </Grid.Row>
        ))}
        <br />
        {(touched || submitFailed) && error && <span>{error}</span>}
      </Grid> */}
    </ul>
  );
};

export default PartnerArrList;
