'use client';

import { useState } from 'react';
import { useEffect } from 'react';
import { Todo } from '@/types/todo';
import { todoApi } from '@/lib/api';
import { Check, Edit, Trash2, X, Save } from 'lucide-react';

interface TodoItemProps {
  todo: Todo;
  onUpdate: (updatedTodo: Todo) => void;
  onDelete: (id: number) => void;
}

export default function TodoItem({ todo, onUpdate, onDelete }: TodoItemProps) {
  const [isEditing, setIsEditing] = useState(false);
  const [editTitle, setEditTitle] = useState(todo.title);
  const [editDescription, setEditDescription] = useState(todo.description || '');
  const [isLoading, setIsLoading] = useState(false);

  useEffect(() => {
    if (isEditing) {
      setEditTitle(todo.title);
      setEditDescription(todo.description || '');
    }
  }, [isEditing, todo]);

  const handleToggle = async () => {
    try {
      setIsLoading(true);
      const updatedTodo = await todoApi.toggleTodo(todo.id);
      onUpdate(updatedTodo);
    } catch (error) {
      console.error('Error toggling todo:', error);
    } finally {
      setIsLoading(false);
    }
  };

  const handleSave = async () => {
    try {
      setIsLoading(true);
      const updatedTodo = await todoApi.updateTodo(todo.id, {
        title: editTitle,
        description: editDescription,
        completed: todo.completed,
      });
      onUpdate(updatedTodo);
      setIsEditing(false);
    } catch (error) {
      console.error('Error updating todo:', error);
    } finally {
      setIsLoading(false);
    }
  };

  const handleCancel = () => {
    setEditTitle(todo.title);
    setEditDescription(todo.description || '');
    setIsEditing(false);
  };

  const handleDelete = async () => {
    try {
      setIsLoading(true);
      await todoApi.deleteTodo(todo.id);
      onDelete(todo.id);
    } catch (error) {
      console.error('Error deleting todo:', error);
    } finally {
      setIsLoading(false);
    }
  };

  if (isEditing) {
    return (
      <div className="bg-white p-4 rounded-lg shadow-sm border border-gray-200">
        <div className="space-y-3">
          <input
            type="text"
            value={editTitle}
            onChange={(e) => setEditTitle(e.target.value)}
            className="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-primary-500 focus:border-transparent text-gray-900"
            placeholder="Todo title"
          />
          <textarea
            value={editDescription}
            onChange={(e) => setEditDescription(e.target.value)}
            className="w-full px-3 py-2 border border-gray-300 rounded-md focus:outline-none focus:ring-2 focus:ring-primary-500 focus:border-transparent resize-none text-gray-900"
            placeholder="Description (optional)"
            rows={2}
          />
          <div className="flex justify-end space-x-2">
            <button
              onClick={handleCancel}
              disabled={isLoading}
              className="px-3 py-1 text-gray-600 hover:text-gray-800 disabled:opacity-50"
            >
              <X size={16} />
            </button>
            <button
              onClick={handleSave}
              disabled={isLoading || !editTitle.trim()}
              className="px-3 py-1 text-green-600 hover:text-green-800 disabled:opacity-50"
            >
              <Save size={16} />
            </button>
          </div>
        </div>
      </div>
    );
  }

  return (
    <div className="bg-white p-4 rounded-lg shadow-sm border border-gray-200 hover:shadow-md transition-shadow">
      <div className="flex items-start space-x-3">
        <button
          onClick={handleToggle}
          disabled={isLoading}
          className={`flex-shrink-0 w-5 h-5 rounded-full border-2 flex items-center justify-center transition-colors ${
            todo.completed
              ? 'bg-green-500 border-green-500 text-white'
              : 'border-gray-300 hover:border-green-500'
          } disabled:opacity-50`}
        >
          {todo.completed && <Check size={12} />}
        </button>
        
        <div className="flex-1 min-w-0">
          <h3
            className={`text-lg font-medium ${
              todo.completed ? 'line-through text-gray-500' : 'text-gray-900'
            }`}
          >
            {todo.title}
          </h3>
          {todo.description && (
            <p
              className={`mt-1 text-sm ${
                todo.completed ? 'line-through text-gray-400' : 'text-gray-600'
              }`}
            >
              {todo.description}
            </p>
          )}
          <p className="mt-2 text-xs text-gray-400">
            Created: {new Date(todo.createdAt).toLocaleDateString()}
          </p>
        </div>
        
        <div className="flex space-x-1">
          <button
            onClick={() => {
              setEditTitle(todo.title);
              setEditDescription(todo.description || '');
              setIsEditing(true);
            }}
            disabled={isLoading}
            className="p-1 text-gray-400 hover:text-blue-600 disabled:opacity-50"
          >
            <Edit size={16} />
          </button>
          <button
            onClick={handleDelete}
            disabled={isLoading}
            className="p-1 text-gray-400 hover:text-red-600 disabled:opacity-50"
          >
            <Trash2 size={16} />
          </button>
        </div>
      </div>
    </div>
  );
} 