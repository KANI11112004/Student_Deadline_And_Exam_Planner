import Login from "./pages/Login";
import { getTasks } from "./services/taskService";

function App() {
  const handleGetTasks = async () => {
    try {
      const data = await getTasks();
      console.log(data);
    } catch (error) {
      console.error("Error:", error);
    }
  };

  return (
    <div>
      <h1>Student Deadline & Exam Planner</h1>

      <Login />

      <hr />

      <button onClick={handleGetTasks}>Get Tasks</button>
    </div>
  );
}

export default App;