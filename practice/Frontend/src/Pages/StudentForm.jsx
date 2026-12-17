import { useState,useEffect } from 'react';
import Button from 'react-bootstrap/Button';
import Col from 'react-bootstrap/Col';
import Form from 'react-bootstrap/Form';
import InputGroup from 'react-bootstrap/InputGroup';
import Row from 'react-bootstrap/Row';
import axios from 'axios'
import {Toaster,toast} from 'sonner'
import Table from 'react-bootstrap/Table';


export function StudentForm()
{
    const [name, setName] = useState("");
    const [email,setEmail] = useState("");
    const [marks,setMarks] = useState("");

    const [allStudent,setAllStudent] = useState([]);

    async function Fill(event){
        event.preventDefault();

        const student = {
            name:name,
            email:email,
            marks:Number(marks)
        }
        try{
        let response = await axios.post("http://localhost:8080/student/new",student);
         toast.success(response.data);

        //  setAllStudent((prev)=>[
        
        //     ...prev,
        //     {
        //         name:name,
        //         email:email,
        //         marks:marks
        //     }
        // ]);
          await getStudent();

         setName("");
         setMarks("");
         setEmail("");
        }
        catch(error) {
  
          toast.error(
              typeof error.response?.data === "string"
                  ? error.response.data
                  : error.response?.data?.message || error.message
          );
        }       
    }

    async function getStudent()
    {
      try{
      let studentInfo = await axios.get("http://localhost:8080/student");
      setAllStudent(studentInfo.data);
      }
      catch(error)
      {
        toast.error(
          typeof error.studentInfo?.data === "string"
          ? error.studentInfo.data
          :error.studentInfo?.data?.message || error.message
        );
      }

    }
    
    useEffect(()=>
    {
      getStudent();
    },[]);

  return (
    <>
    <Form onSubmit={Fill} style={{marginLeft:"20px"}}>

         <Row className="mb-3">

        <Form.Group as={Col} md="6" controlId="validationCustom03">
          <Form.Label>Id</Form.Label>
          <Form.Control type="number" placeholder="Id" required style={{width:"100px"}} />
          <Form.Control.Feedback type="invalid">
            Please provide a valid Id.
          </Form.Control.Feedback>
        </Form.Group>
        </Row>

      <Row className="mb-3">
        <Form.Group as={Col} md="4" controlId="validationCustom01">
          <Form.Label>Name</Form.Label>
          <Form.Control
            required
            type="text"
            placeholder="Full name"
            value={name}
            onChange={(e)=>{setName(e.target.value)}}
          />
          <Form.Control.Feedback>Looks good!</Form.Control.Feedback>
        </Form.Group>
        
        <Form.Group as={Col} md="4" controlId="validationCustomUsername">
          <Form.Label>Email</Form.Label>
          <InputGroup hasValidation>
            <InputGroup.Text id="inputGroupPrepend">@</InputGroup.Text>
            <Form.Control
              type="email"
              placeholder="Username"
              aria-describedby="inputGroupPrepend"
              required
              value={email}
              onChange={(e)=>{setEmail(e.target.value)}}
            />
            <Form.Control.Feedback type="invalid">
              Please choose a username.
            </Form.Control.Feedback>
          </InputGroup>
          <br />
        </Form.Group>
      </Row>
      <Row className="mb-3">
        <Form.Group as={Col} md="6" controlId="validationCustom03">
          <Form.Label>Marks</Form.Label>
          <Form.Control type="number" value={marks} placeholder="Marks" required style={{width:"100px"}} onChange={(e)=>{setMarks(e.target.value)}}/>
          <Form.Control.Feedback type="invalid">
            Please provide a valid marks.
          </Form.Control.Feedback>
        </Form.Group>
    
      </Row>
      <Form.Group className="mb-3">
        <Form.Check
          required
          label="Agree to terms and conditions"
          feedback="You must agree before submitting."
          feedbackType="invalid"
        />
      </Form.Group>
      <Button type="submit">Submit form</Button>
    </Form>

     <Toaster position='top-right' richColors/>

     <div>

    <Table striped bordered hover>
      <thead>
        <tr>
          <th>Id</th>
          <th> Name</th>
          <th>Email</th>
          <th>Marks</th>
        </tr>
      </thead>
      <tbody>
        {allStudent.map((student)=>(
        
        <tr key={student.id}>
            <td>{student.id}</td>
            <td>{student.name}</td>
            <td>{student.email}</td>
            <td>{student.marks}</td>
        </tr>

        ))}
       
       
      </tbody>
    </Table>

     </div>
     </>

     
  );

 
}

