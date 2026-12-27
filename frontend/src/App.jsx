
import { useEffect, useState } from "react";
import "./App.css";

const API = "http://localhost:8082/api/resources";

function App() {
  const [resources, setResources] = useState([]);
  const [totalCost, setTotalCost] = useState(0);
  const [form, setForm] = useState({
    resourceName: "",
    resourceType: "Virtual Machine",
    cpuUsage: "",
    memoryUsage: "",
    status: "Running",
    estimatedCost: ""
  });

  const loadData = async () => {
    try {
      const response = await fetch(API);
      const data = await response.json();
      setResources(data);

      const costResponse = await fetch(`${API}/total-cost`);
      const cost = await costResponse.json();
      setTotalCost(cost);
    } catch (error) {
      alert("Cannot connect to CloudGuard backend. Please check the server.");
    }
  };

  useEffect(() => {
    loadData();
  }, []);

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const addResource = async (e) => {
    e.preventDefault();

    const response = await fetch(API, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        ...form,
        cpuUsage: Number(form.cpuUsage),
        memoryUsage: Number(form.memoryUsage),
        estimatedCost: Number(form.estimatedCost)
      })
    });

    if (response.ok) {
      setForm({
        resourceName: "",
        resourceType: "Virtual Machine",
        cpuUsage: "",
        memoryUsage: "",
        status: "Running",
        estimatedCost: ""
      });
      loadData();
    } else {
      alert("Unable to add resource. Please check the entered values.");
    }
  };

  const deleteResource = async (id) => {
    if (!window.confirm("Delete this resource?")) return;

    const response = await fetch(`${API}/${id}`, {
      method: "DELETE"
    });

    if (response.ok) loadData();
    else alert("Unable to delete resource.");
  };

  const highCpu = resources.filter(r => r.cpuUsage > 80).length;
  const highMemory = resources.filter(r => r.memoryUsage > 80).length;

  return (
    <div className="dashboard">
      <header className="header">
        <div>
          <h1>☁ CloudGuard</h1>
          <p>Intelligent Cloud Resource Monitoring</p>
        </div>
        <span className="live">● System Dashboard</span>
      </header>

      <main>
        <h2>Dashboard Overview</h2>
        <p className="subtitle">Monitor and manage your cloud resources.</p>

        <section className="cards">
          <div className="card">
            <span>Total Resources</span>
            <h2>{resources.length}</h2>
          </div>
          <div className="card">
            <span>High CPU Usage</span>
            <h2>{highCpu}</h2>
          </div>
          <div className="card">
            <span>High Memory Usage</span>
            <h2>{highMemory}</h2>
          </div>
          <div className="card">
            <span>Estimated Total Cost</span>
            <h2>₹{totalCost.toLocaleString("en-IN")}</h2>
          </div>
        </section>

        <section className="panel">
          <h2>Add Cloud Resource</h2>
          <form onSubmit={addResource} className="resource-form">
            <input name="resourceName" placeholder="Resource Name"
              value={form.resourceName} onChange={handleChange} required />

            <select name="resourceType" value={form.resourceType} onChange={handleChange}>
              <option>Virtual Machine</option>
              <option>Database</option>
              <option>Storage</option>
              <option>Server</option>
            </select>

            <input name="cpuUsage" type="number" min="0" max="100"
              placeholder="CPU Usage %" value={form.cpuUsage}
              onChange={handleChange} required />

            <input name="memoryUsage" type="number" min="0" max="100"
              placeholder="Memory Usage %" value={form.memoryUsage}
              onChange={handleChange} required />

            <select name="status" value={form.status} onChange={handleChange}>
              <option>Running</option>
              <option>Stopped</option>
              <option>Idle</option>
            </select>

            <input name="estimatedCost" type="number" min="0" step="0.01"
              placeholder="Estimated Cost ₹" value={form.estimatedCost}
              onChange={handleChange} required />

            <button type="submit">+ Add Resource</button>
          </form>
        </section>

        <section className="panel">
          <div className="table-heading">
            <h2>Cloud Resources</h2>
            <button onClick={loadData} className="refresh">↻ Refresh</button>
          </div>

          <div className="table-scroll">
            <table>
              <thead>
                <tr>
                  <th>Name</th>
                  <th>Type</th>
                  <th>CPU</th>
                  <th>Memory</th>
                  <th>Status</th>
                  <th>Cost (₹)</th>
                  <th>Action</th>
                </tr>
              </thead>
              <tbody>
                {resources.map(resource => (
                  <tr key={resource.id}>
                    <td>{resource.resourceName}</td>
                    <td>{resource.resourceType}</td>
                    <td>{resource.cpuUsage}%</td>
                    <td>{resource.memoryUsage}%</td>
                    <td>{resource.status}</td>
                    <td>{resource.estimatedCost}</td>
                    <td>
                      <button className="delete"
                        onClick={() => deleteResource(resource.id)}>
                        Delete
                      </button>
                    </td>
                  </tr>
                ))}
                {resources.length === 0 && (
                  <tr>
                    <td colSpan="7">No cloud resources found.</td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>
        </section>
      </main>
      <footer>CloudGuard | Cloud Resource Monitoring Platform</footer>
    </div>
  );
}

export default App;
