import React from "react";
import { renderTextField } from "../formcomponents";
import { Field } from "redux-form";
import { Grid, Button } from "semantic-ui-react";
import ImageUploadField from "../formcomponents/ImageUploadField";
const FileListUpload = ({ fields, meta: { touched, error, submitFailed } }) => (
  <ul>
    {fields.map((item, index) => (
      <Grid columns={4}>
        <Grid.Row>
          <li key={index} style={{ listStyleType: "none" }}>
            <Button
              type="button"
              floated="left"
              negative
              onClick={() => fields.remove(index)}
            >
              X
            </Button>
          </li>
          <Grid.Column>
            <Field
              name={`${item}.fileType`}
              type="text"
              component={renderTextField}
              label="Name"
            />
          </Grid.Column>
          <Grid.Column>
            {" "}
            <Field
              name={`${item}.fileName`}
              type="file"
              component={ImageUploadField}
              label="File"
            />
          </Grid.Column>
          <Grid.Column>
            {" "}
            <Field
              name={`${item}.fileExpiry`}
              type="Date"
              component={renderTextField}
              label="Last Name"
            />
          </Grid.Column>
          <Grid.Column>
            {" "}
            <Field
              name={`${item}.fileDescription`}
              type="text"
              component={renderTextField}
              label="fileDescription"
            />
          </Grid.Column>
        </Grid.Row>
      </Grid>
    ))}
    <br />
    <li style={{ listStyleType: "none" }}>
      <Button
        type="button"
        positive
        floated="right"
        onClick={() => fields.push({})}
      >
        Add Another One
      </Button>
      {(touched || submitFailed) && error && <span>{error}</span>}
    </li>
  </ul>
);
export default FileListUpload;
