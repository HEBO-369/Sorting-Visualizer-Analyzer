import streamlit as st
import pandas as pd
import plotly.express as px
import requests
import plotly.graph_objects as go

st.set_page_config(page_title="Algorithm Profiler", layout="wide")

# ==========================================
# 1. Report Header & Theoretical Section
# ==========================================
st.markdown("""
<div style="text-align: center; border-bottom: 2px solid #3498db; padding-bottom: 20px; margin-bottom: 30px;">
    <h1>Sorting Algorithms Performance Analysis & Visualization</h1>
    <h3>Final Lab Report</h3>
    <p style="font-size: 18px;"><b>Submitted by:</b> Mohamed Wahban - 23010729 <br>
    <b>Department:</b> Computer and Systems Engineering, Alexandria University</p>
</div>

## 1. Design and Code Structure
The system is designed using a decoupled, modern three-tier architecture:
* **Backend (Simulation & Logic):** Developed in **Java Spring Boot**. It exposes a RESTful API to execute six standard algorithms (Selection, Insertion, Bubble, Merge, Heap, Quick Sort). It handles array generation (Random, Sorted, Reverse) and tracks granular execution details.
* **Frontend (Visualization):** Built with **Vanilla HTML/CSS/JavaScript**. It utilizes the **GSAP (GreenSock)** library for high-performance, timeline-based animations, allowing precise playback controls (play, pause, reverse, speed).
* **Data Analysis (Reporting):** Built using **Python (Streamlit & Plotly)**. It aggregates performance metrics across multiple runs and generates visual comparisons.

## 2. Design Decisions
* **GSAP Timeline vs. `setInterval`:** Chosen to allow absolute control over the animation state. This enabled robust step-by-step execution and reverse playback capabilities without losing DOM synchronization.
* **Action-Based DTOs:** Instead of transmitting the entire array state per step, the backend sends lightweight DTOs describing the *action* (e.g., `SWAP`, `COMPARE`, `OVERWRITE`) and active indices. This drastically reduces payload size and optimizes rendering.
* **`MetricRecorder` Utility:** Created in Java to compute min, max, and average metrics on-the-fly during simulation runs, preventing memory overload while ensuring statistical accuracy.
* **Responsive Flexbox UI:** Implemented a dynamic CSS layout with `flex: 1 1 0` to ensure visualization bars automatically scale and fit perfectly, preventing overflow for arrays up to 100 elements.

---
## 3. Sorting Comparison and Analysis
*(The data and charts below represent the aggregated results of our algorithmic simulations).*
""", unsafe_allow_html=True)



with st.sidebar:
    st.header("Settings")
    array_size = st.number_input("Array Size", min_value=10, max_value=100000, value=1000)
    num_runs = st.number_input("Number of Runs", min_value=1, max_value=10000, value=5)
    generate_btn = st.button("Generate Report", type="primary")

if generate_btn:
    with st.spinner("Burning the CPU ...... Please wait!"):
        try:
            payload = {"arraySize": array_size, "numRuns": num_runs}
            response = requests.post("http://localhost:8080/api/simulate", json=payload)
            
            if response.status_code == 200:
                raw_data = response.json()
                dfs = {}
                all_data = []
                
                scenarios = ["Random", "Sorted", "Reverse"]
                
                for scenario in scenarios:
                    rows = []
                    if scenario in raw_data:
                        for algo in raw_data[scenario]:
                            row = {
                                "Algorithm": algo["algorithm"],
                                "Time Max (ms)": algo["time"]["max"] / 1_000_000,
                                "Time Min (ms)": algo["time"]["min"] / 1_000_000,
                                "Time (ms) avg": algo["time"]["avg"] / 1_000_000,
                                "Comparisons Max": algo["comparisons"]["max"],
                                "Comparisons Min": algo["comparisons"]["min"],
                                "Comparisons avg": algo["comparisons"]["avg"],
                                "Swaps Max": algo["swaps"]["max"],
                                "Swaps Min": algo["swaps"]["min"],
                                "Swaps avg": algo["swaps"]["avg"]
                            }
                            rows.append(row)
                            
                            # Add to combined data for plotting
                            flat_row = row.copy()
                            flat_row["Scenario"] = scenario
                            all_data.append(flat_row)
                            
                    dfs[scenario] = pd.DataFrame(rows)
                
                combined_df = pd.DataFrame(all_data)
                
                
                def apply_style(df):
                    numeric_cols = df.select_dtypes(include=['number']).columns
                    return df.style.highlight_min(subset=numeric_cols, color='#2ecc71') \
                                .highlight_max(subset=numeric_cols, color='#e74c3c') \
                                .format(thousands=",", precision=2, subset=numeric_cols)


                st.header("Data Tables")

                st.subheader(" Random Array")
                st.dataframe(dfs["Random"].set_index("Algorithm").style.highlight_min(color='#2ecc71').highlight_max(color='#e74c3c').format(thousands=",", precision=2), use_container_width=True)
                st.subheader("Sorted Array")
                st.dataframe(dfs["Sorted"].set_index("Algorithm").style.highlight_min(color='#2ecc71').highlight_max(color='#e74c3c').format(thousands=",", precision=2), use_container_width=True)
                st.subheader("Reverse Sorted")
                st.dataframe(dfs["Reverse"].set_index("Algorithm").style.highlight_min(color='#2ecc71').highlight_max(color='#e74c3c').format(thousands=",", precision=2), use_container_width=True)

                st.markdown("---")


                st.header("Visual Comparisons")
                fig_time = px.bar(
                    combined_df, x="Algorithm", y="Time (ms) avg", color="Scenario", barmode="group",
                    title="1. Average Execution Time (Lower is better)",
                    color_discrete_sequence=["#3498db", "#2ecc71", "#e74c3c"]
                )
                st.plotly_chart(fig_time, use_container_width=True)
    
                fig_comp = px.bar(
                        combined_df, x="Algorithm", y="Comparisons avg", color="Scenario", barmode="group",
                        title="2. Total Comparisons (Lower is better)",
                        color_discrete_sequence=["#3498db", "#2ecc71", "#e74c3c"]
                    )
                st.plotly_chart(fig_comp, use_container_width=True)

                fig_swaps = px.bar(
                        combined_df, x="Algorithm", y="Swaps avg", color="Scenario", barmode="group",
                        title="3. Total Swaps (Lower is better)",
                        color_discrete_sequence=["#3498db", "#2ecc71", "#e74c3c"]
                    )
                st.plotly_chart(fig_swaps, use_container_width=True)
                
                
                st.header("Performance Trends")
                
                scenario_order = {"Scenario": ["Random", "Sorted", "Reverse"]}

                fig_time = px.line(
                    combined_df, x="Scenario", y="Time (ms) avg", color="Algorithm", markers=True,
                    title="1. Execution Time (Lower is Better)",
                    category_orders=scenario_order
                )
                fig_time.update_traces(line=dict(width=3), marker=dict(size=8))

                fig_comp = px.line(
                    combined_df, x="Scenario", y="Comparisons avg", color="Algorithm", markers=True,
                    title="2. Total Comparisons",
                    category_orders=scenario_order
                )
                fig_comp.update_traces(line=dict(width=3), marker=dict(size=8))

                fig_swaps = px.line(
                    combined_df, x="Scenario", y="Swaps avg", color="Algorithm", markers=True,
                    title="3. Total Swaps",
                    category_orders=scenario_order
                )
                fig_swaps.update_traces(line=dict(width=3), marker=dict(size=8))
                column1, column2, column3 = st.columns(3)
                with column1:
                    st.plotly_chart(fig_time, use_container_width=True)
                with column2:
                    st.plotly_chart(fig_comp, use_container_width=True)
                with column3:
                    st.plotly_chart(fig_swaps, use_container_width=True)

                
                st.header("Visual Comparisons (Min, Max, Avg)")

                metrics = [
                    ("1. Execution Time (ms)", "Time Min (ms)", "Time (ms) avg", "Time Max (ms)", "Time (ms)"),
                    ("2. Total Comparisons", "Comparisons Min", "Comparisons avg", "Comparisons Max", "Comparisons"),
                    ("3. Total Swaps", "Swaps Min", "Swaps avg", "Swaps Max", "Swaps")
                ]

                algorithms = combined_df["Algorithm"].unique()

                for metric_title, min_col, avg_col, max_col, y_label in metrics:
                    st.subheader(f"{metric_title}")
                    
                    for i in range(0, len(algorithms), 3):
                        cols = st.columns(3) 
                        
                        for j in range(3):
                            if i + j < len(algorithms):
                                algo = algorithms[i + j]
                                algo_df = combined_df[combined_df["Algorithm"] == algo]
                                
                                fig = go.Figure()
                                
                                fig.add_trace(go.Scatter(x=algo_df["Scenario"], y=algo_df[max_col], 
                                                        mode='lines+markers', name='Max', 
                                                        line=dict(color='#e74c3c', width=2, dash='dash')))
                                
                                fig.add_trace(go.Scatter(x=algo_df["Scenario"], y=algo_df[avg_col], 
                                                        mode='lines+markers', name='Average', 
                                                        line=dict(color='#3498db', width=4)))
                                
                                fig.add_trace(go.Scatter(x=algo_df["Scenario"], y=algo_df[min_col], 
                                                        mode='lines+markers', name='Min', 
                                                        line=dict(color='#2ecc71', width=2, dash='dash')))
                                
                                fig.update_layout(
                                    title=f"<b>{algo}</b>",
                                    yaxis_title=y_label,
                                    xaxis=dict(categoryorder='array', categoryarray=['Random','Sorted' , 'Reverse']),
                                    margin=dict(l=20, r=20, t=50, b=20),
                                    legend=dict(orientation="h", yanchor="bottom", y=1.02, xanchor="right", x=1)
                                )
                                
                                cols[j].plotly_chart(fig, use_container_width=True)
                                
                    st.markdown("---")
                
                
                

            else:
                st.error(f"Server Error: {response.status_code}")
        except Exception as e:
            st.error(f"Connection failed!{e}")
else:
    st.info("Set your parameters in the sidebar and click 'Generate Report'.")
    
    

st.markdown("---")
st.header("4. Sample Outputs for Sorting Visualization")
st.markdown("Upload screenshots of your GSAP frontend visualization here to include them in the final PDF report.")

uploaded_files = st.file_uploader("Upload GSAP Screenshots (PNG/JPG)", accept_multiple_files=True, type=['png', 'jpg', 'jpeg'])
if uploaded_files:
    cols = st.columns(len(uploaded_files))
    for idx, file in enumerate(uploaded_files):
        with cols[idx]:
            st.image(file, caption=f"Visualization Sample {idx+1}", use_container_width=True)