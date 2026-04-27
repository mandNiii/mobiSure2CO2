import React, { useEffect, useState } from "react";
import GestionService from "../Gestion/services/GestionService";

const PriorityTask = ({ userId }) => {
    const [tasks, setTasks] = useState([]);
    const [loading, setLoading] = useState(true);
  
    useEffect(() => {
      // Récupération des tâches prioritaires
      const fetchTasks = async () => {
        try {
          const priorityTasks = await GestionService.getPriorityTasks(userId);
          setTasks(priorityTasks);
        } catch (error) {
          console.error("Erreur lors de la récupération des tâches prioritaires :", error.message);
        } finally {
          setLoading(false);
        }
      };
  
      fetchTasks();
    }, [userId]);
  
    return (
        <div className="card shadow-sm border-0">
          <div className="card-header bg-primary text-white">
            <h5 className="mb-0">Tâches prioritaires</h5>
          </div>
          <div className="card-body">
            {loading ? (
              <div className="text-center">
                <div className="spinner-border text-primary" role="status">
                  <span className="visually-hidden">Chargement...</span>
                </div>
              </div>
            ) : tasks.length > 0 ? (
              <ul className="list-group list-group-flush">
                {tasks.map((task) => (
                  <li key={task.id} className="list-group-item">
                    <h6 className="mb-1 text-primary">{task.title}</h6>
                    <p className="mb-0 text-muted">{task.description}</p>
                  </li>
                ))}
              </ul>
            ) : (
              <p className="text-muted text-center mb-0">Aucune tâche prioritaire trouvée.</p>
            )}
          </div>
        </div>
      );
    };
  
  export default PriorityTask;