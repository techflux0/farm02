cmake_minimum_required(VERSION 3.18.1)

project("nativeassets")

add_library(
    Farm
    SHARED
    assets.cpp
    admob.cpp
)

find_library(
    log-lib
    log
)

target_link_libraries(
    Farm
    ${log-lib}
)