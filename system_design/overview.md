# Design of the Current Farm Management Application

## Requirements

- farm and crop management
- user could upload videos to generate 3D model of the crops (plum tree only?) and crop analysis
- operator could create Q&As with the low code feature
- there could be a miniprogram that upload images one by one to get the crop parameters
- use langchain to build a workflow?

## Access Control

Roles: root | admin | operator | user

### Farm Related Accessiiblities

Farm

|          | CREATE | READ | UPDATE | DELETE |
| -------- | ------ | ---- | ------ | ------ |
| admin    | o      | o    | o      | o      |
| operator | x      | o    | x      | x      |
| user     | x      | o    | o      | x      |

Farm Point

|          | CREATE | READ | UPDATE | DELETE |
| -------- | ------ | ---- | ------ | ------ |
| admin    | o      | o    | o      | o      |
| operator | x      | o    | x      | x      |
| user     | x      | o    | x      | x      |

Crop

|          | CREATE | READ | UPDATE | DELETE |
| -------- | ------ | ---- | ------ | ------ |
| admin    | x      | o    | x      | o      |
| operator | o      | o    | x      | o      |
| user     | x      | o    | x      | x      |

- admin is the administrator of an farm organization
- admin assigns which operators to insert crop data (on console)
- operators could create crop data by running the scripts for batches of images (on console) or opearting on the miniprogram one by one (with location)
- root role manages the organization admin accounts (on console)

## Details

### Crop Information Histories

- every uploaded crop should not be updated but we can delete the wrong ones
- there could be a separated table to record the histories of the crop upload

```text
farms: id, ...
crop_histories: id, farm_id, ...
crops: id, farm_id, history_id, ...
// query the crop upload histories of a farm and display it
// choose one history date to get the real crop data
```

For example: show a farm -> histories with date -> choose a history -> query crops with history_id -> show the crops
