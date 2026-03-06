# AlgoVision: Sorting Visualizer & Performance Analyzer

A comprehensive full-stack application designed to visualize, simulate, and analyze the performance of various sorting algorithms. 

## Features
- **Interactive Visualization:** High-performance, timeline-based animations using **GSAP** with full playback controls (Play, Pause, Reverse, Speed).
- **Multiple Algorithms:** Supports Bubble, Selection, Insertion, Merge, Quick, and Heap Sort.
- **Granular Execution Details:** Tracks the exact number of comparisons, swaps, and execution time dynamically.
- **Data Analytics Dashboard:** Generates an in-depth performance report with 18 dynamic plots using **Streamlit** and **Plotly**.
- **File Parsing:** Accepts custom array inputs via `.txt` files.

## Tech Stack
- **Backend:** Java, Spring Boot, REST API
- **Frontend:** Vanilla HTML/CSS/JavaScript, GSAP (GreenSock)
- **Data Analysis:** Python, Streamlit, Pandas, Plotly, Requests

## Architecture Design
The system uses a decoupled three-tier architecture:
1. **Simulation Engine (Backend):** Processes the arrays and generates lightweight Action-Based DTOs (`COMPARE`, `SWAP`, `OVERWRITE`) rather than sending entire array states.
2. **Animation Engine (Frontend):** Consumes the DTOs and translates them into smooth CSS flexbox transitions using a GSAP Timeline.
3. **Analytics Engine (Reporting):** Calls the backend simulation endpoints to aggregate Min, Max, and Average metrics across thousands of runs for Random, Sorted, and Reversed arrays.

## How to Run
1. **Start the Backend:** Run the Spring Boot application (Default port: `8080`).
2. **Start the Visualizer:** Open `index.html` in any modern web browser.
3. **Start the Dashboard:** Run the following command in the Python directory:
   ```bash
   streamlit run app.py
